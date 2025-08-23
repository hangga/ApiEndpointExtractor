package com.github.tamir7.contacts;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import com.github.tamir7.contacts.Contact;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class Query {
    private final Context context;
    private List<Query> innerQueries;
    private final Map<String, Where> mimeWhere = new HashMap();
    private Where defaultWhere = null;
    private Set<Contact.Field> include = new HashSet();

    Query(Context context) {
        this.context = context;
        this.include.addAll(Arrays.asList(Contact.Field.values()));
    }

    public Query whereContains(Contact.Field field, Object obj) {
        addNewConstraint(field, Where.contains(field.getColumn(), obj));
        return this;
    }

    public Query whereStartsWith(Contact.Field field, Object obj) {
        addNewConstraint(field, Where.startsWith(field.getColumn(), obj));
        return this;
    }

    public Query whereEqualTo(Contact.Field field, Object obj) {
        addNewConstraint(field, Where.equalTo(field.getColumn(), obj));
        return this;
    }

    public Query whereNotEqualTo(Contact.Field field, Object obj) {
        addNewConstraint(field, Where.notEqualTo(field.getColumn(), obj));
        return this;
    }

    public Query hasPhoneNumber() {
        this.defaultWhere = addWhere(this.defaultWhere, Where.notEqualTo("has_phone_number", 0));
        return this;
    }

    public Query or(List<Query> list) {
        this.innerQueries = list;
        return this;
    }

    public Query include(Contact.Field... fieldArr) {
        this.include.clear();
        this.include.addAll(Arrays.asList(fieldArr));
        return this;
    }

    public List<Contact> find() {
        List<Long> arrayList = new ArrayList<>();
        List<Query> list = this.innerQueries;
        if (list != null) {
            Iterator<Query> it = list.iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().findInner());
            }
        } else {
            if (this.mimeWhere.isEmpty()) {
                return find(null);
            }
            for (Map.Entry<String, Where> entry : this.mimeWhere.entrySet()) {
                arrayList = findIds(arrayList, entry.getKey(), entry.getValue());
            }
        }
        return find(arrayList);
    }

    private List<Long> findIds(List<Long> list, String str, Where where) {
        String[] strArr = {"contact_id"};
        Where whereAddWhere = addWhere(Where.equalTo("mimetype", str), where);
        if (!list.isEmpty()) {
            whereAddWhere = addWhere(whereAddWhere, Where.in("contact_id", new ArrayList(list)));
        }
        Cursor cursorQuery = this.context.getContentResolver().query(ContactsContract.Data.CONTENT_URI, strArr, whereAddWhere.toString(), null, "contact_id");
        ArrayList arrayList = new ArrayList();
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                arrayList.add(new CursorHelper(cursorQuery).getContactId());
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    private List<Long> findInner() {
        List<Long> arrayList = new ArrayList<>();
        if (this.mimeWhere.isEmpty()) {
            Cursor cursorQuery = this.context.getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"contact_id"}, this.defaultWhere.toString(), null, "contact_id");
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    arrayList.add(new CursorHelper(cursorQuery).getContactId());
                }
                cursorQuery.close();
            }
        } else {
            for (Map.Entry<String, Where> entry : this.mimeWhere.entrySet()) {
                arrayList = findIds(arrayList, entry.getKey(), entry.getValue());
            }
        }
        return arrayList;
    }

    private List<Contact> find(List<Long> list) {
        Where whereIn;
        if (list == null) {
            whereIn = this.defaultWhere;
        } else {
            if (list.isEmpty()) {
                return new ArrayList();
            }
            whereIn = Where.in("contact_id", new ArrayList(list));
        }
        Cursor cursorQuery = this.context.getContentResolver().query(ContactsContract.Data.CONTENT_URI, buildProjection(), addWhere(whereIn, buildWhereFromInclude()).toString(), null, "display_name");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                CursorHelper cursorHelper = new CursorHelper(cursorQuery);
                Long contactId = cursorHelper.getContactId();
                Contact contact = (Contact) linkedHashMap.get(contactId);
                if (contact == null) {
                    contact = new Contact();
                    linkedHashMap.put(contactId, contact);
                }
                contact.setId(contactId);
                updateContact(contact, cursorHelper);
            }
            cursorQuery.close();
        }
        return new ArrayList(linkedHashMap.values());
    }

    private Where buildWhereFromInclude() {
        HashSet hashSet = new HashSet();
        for (Contact.Field field : this.include) {
            if (field.getMimeType() != null) {
                hashSet.add(field.getMimeType());
            }
        }
        return Where.in("mimetype", new ArrayList(hashSet));
    }

    private void addNewConstraint(Contact.Field field, Where where) {
        if (field.getMimeType() == null) {
            this.defaultWhere = addWhere(this.defaultWhere, where);
        } else {
            this.mimeWhere.put(field.getMimeType(), addWhere(this.mimeWhere.get(field.getMimeType()), where));
        }
    }

    private void updateContact(Contact contact, CursorHelper cursorHelper) {
        String displayName = cursorHelper.getDisplayName();
        if (displayName != null) {
            contact.addDisplayName(displayName);
        }
        String photoUri = cursorHelper.getPhotoUri();
        if (photoUri != null) {
            contact.addPhotoUri(photoUri);
        }
        switch (cursorHelper.getMimeType()) {
            case "vnd.android.cursor.item/phone_v2":
                PhoneNumber phoneNumber = cursorHelper.getPhoneNumber();
                if (phoneNumber != null) {
                    contact.addPhoneNumber(phoneNumber);
                    break;
                }
                break;
            case "vnd.android.cursor.item/email_v2":
                Email email = cursorHelper.getEmail();
                if (email != null) {
                    contact.addEmail(email);
                    break;
                }
                break;
            case "vnd.android.cursor.item/contact_event":
                Event event = cursorHelper.getEvent();
                if (event != null) {
                    contact.addEvent(event);
                    break;
                }
                break;
            case "vnd.android.cursor.item/name":
                String givenName = cursorHelper.getGivenName();
                if (givenName != null) {
                    contact.addGivenName(givenName);
                }
                String familyName = cursorHelper.getFamilyName();
                if (familyName != null) {
                    contact.addFamilyName(familyName);
                    break;
                }
                break;
            case "vnd.android.cursor.item/organization":
                String companyName = cursorHelper.getCompanyName();
                if (companyName != null) {
                    contact.addCompanyName(companyName);
                }
                String companyTitle = cursorHelper.getCompanyTitle();
                if (companyTitle != null) {
                    contact.addCompanyTitle(companyTitle);
                    break;
                }
                break;
            case "vnd.android.cursor.item/website":
                String website = cursorHelper.getWebsite();
                if (website != null) {
                    contact.addWebsite(website);
                    break;
                }
                break;
            case "vnd.android.cursor.item/note":
                String note = cursorHelper.getNote();
                if (note != null) {
                    contact.addNote(note);
                    break;
                }
                break;
            case "vnd.android.cursor.item/postal-address_v2":
                Address address = cursorHelper.getAddress();
                if (address != null) {
                    contact.addAddress(address);
                    break;
                }
                break;
        }
    }

    private String[] buildProjection() {
        HashSet hashSet = new HashSet();
        for (Contact.InternalField internalField : Contact.InternalField.values()) {
            hashSet.add(internalField.getColumn());
        }
        Iterator<Contact.Field> it = this.include.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getColumn());
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    private Where addWhere(Where where, Where where2) {
        return where == null ? where2 : where.and(where2);
    }
}
