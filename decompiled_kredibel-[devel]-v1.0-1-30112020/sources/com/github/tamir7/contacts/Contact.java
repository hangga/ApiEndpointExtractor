package com.github.tamir7.contacts;

import com.github.tamir7.contacts.Event;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class Contact {
    private String companyName;
    private String companyTitle;
    private String displayName;
    private String familyName;
    private String givenName;

    /* renamed from: id, reason: collision with root package name */
    private Long f7id;
    private String note;
    private String photoUri;
    private final Set<PhoneNumber> phoneNumbers = new HashSet();
    private final Set<Email> emails = new HashSet();
    private final Set<Event> events = new HashSet();
    private final Set<String> websites = new HashSet();
    private final Set<Address> addresses = new HashSet();

    interface AbstractField {
        String getColumn();

        String getMimeType();
    }

    public enum Field implements AbstractField {
        ContactId(null, "contact_id"),
        DisplayName(null, "display_name"),
        GivenName("vnd.android.cursor.item/name", "data2"),
        FamilyName("vnd.android.cursor.item/name", "data3"),
        PhoneNumber("vnd.android.cursor.item/phone_v2", "data1"),
        PhoneType("vnd.android.cursor.item/phone_v2", "data2"),
        PhoneLabel("vnd.android.cursor.item/phone_v2", "data3"),
        PhoneNormalizedNumber("vnd.android.cursor.item/phone_v2", "data4"),
        Email("vnd.android.cursor.item/email_v2", "data1"),
        EmailType("vnd.android.cursor.item/email_v2", "data2"),
        EmailLabel("vnd.android.cursor.item/email_v2", "data3"),
        PhotoUri(null, "photo_uri"),
        EventStartDate("vnd.android.cursor.item/contact_event", "data1"),
        EventType("vnd.android.cursor.item/contact_event", "data2"),
        EventLabel("vnd.android.cursor.item/contact_event", "data3"),
        CompanyName("vnd.android.cursor.item/organization", "data1"),
        CompanyTitle("vnd.android.cursor.item/organization", "data4"),
        Website("vnd.android.cursor.item/website", "data1"),
        Note("vnd.android.cursor.item/note", "data1"),
        Address("vnd.android.cursor.item/postal-address_v2", "data1"),
        AddressType("vnd.android.cursor.item/postal-address_v2", "data2"),
        AddressStreet("vnd.android.cursor.item/postal-address_v2", "data4"),
        AddressCity("vnd.android.cursor.item/postal-address_v2", "data7"),
        AddressRegion("vnd.android.cursor.item/postal-address_v2", "data8"),
        AddressPostcode("vnd.android.cursor.item/postal-address_v2", "data9"),
        AddressCountry("vnd.android.cursor.item/postal-address_v2", "data10"),
        AddressLabel("vnd.android.cursor.item/postal-address_v2", "data3");

        private final String column;
        private final String mimeType;

        Field(String str, String str2) {
            this.mimeType = str;
            this.column = str2;
        }

        @Override // com.github.tamir7.contacts.Contact.AbstractField
        public String getColumn() {
            return this.column;
        }

        @Override // com.github.tamir7.contacts.Contact.AbstractField
        public String getMimeType() {
            return this.mimeType;
        }
    }

    enum InternalField implements AbstractField {
        MimeType(null, "mimetype");

        private final String column;
        private final String mimeType;

        InternalField(String str, String str2) {
            this.mimeType = str;
            this.column = str2;
        }

        @Override // com.github.tamir7.contacts.Contact.AbstractField
        public String getColumn() {
            return this.column;
        }

        @Override // com.github.tamir7.contacts.Contact.AbstractField
        public String getMimeType() {
            return this.mimeType;
        }
    }

    Contact() {
    }

    void setId(Long l) {
        this.f7id = l;
    }

    Contact addDisplayName(String str) {
        this.displayName = str;
        return this;
    }

    Contact addGivenName(String str) {
        this.givenName = str;
        return this;
    }

    Contact addFamilyName(String str) {
        this.familyName = str;
        return this;
    }

    Contact addPhoneNumber(PhoneNumber phoneNumber) {
        this.phoneNumbers.add(phoneNumber);
        return this;
    }

    Contact addPhotoUri(String str) {
        this.photoUri = str;
        return this;
    }

    Contact addEmail(Email email) {
        this.emails.add(email);
        return this;
    }

    Contact addEvent(Event event) {
        this.events.add(event);
        return this;
    }

    Contact addCompanyName(String str) {
        this.companyName = str;
        return this;
    }

    Contact addCompanyTitle(String str) {
        this.companyTitle = str;
        return this;
    }

    Contact addWebsite(String str) {
        this.websites.add(str);
        return this;
    }

    Contact addNote(String str) {
        this.note = str;
        return this;
    }

    Contact addAddress(Address address) {
        this.addresses.add(address);
        return this;
    }

    public Long getId() {
        return this.f7id;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getGivenName() {
        return this.givenName;
    }

    public String getFamilyName() {
        return this.familyName;
    }

    public List<PhoneNumber> getPhoneNumbers() {
        Set<PhoneNumber> set = this.phoneNumbers;
        return Arrays.asList(set.toArray(new PhoneNumber[set.size()]));
    }

    public String getPhotoUri() {
        return this.photoUri;
    }

    public List<Email> getEmails() {
        Set<Email> set = this.emails;
        return Arrays.asList(set.toArray(new Email[set.size()]));
    }

    public List<Event> getEvents() {
        Set<Event> set = this.events;
        return Arrays.asList(set.toArray(new Event[set.size()]));
    }

    public Event getBirthday() {
        return getEvent(Event.Type.BIRTHDAY);
    }

    public Event getAnniversary() {
        return getEvent(Event.Type.ANNIVERSARY);
    }

    public String getCompanyName() {
        return this.companyName;
    }

    public String getCompanyTitle() {
        return this.companyTitle;
    }

    public List<String> getWebsites() {
        Set<String> set = this.websites;
        return Arrays.asList(set.toArray(new String[set.size()]));
    }

    public String getNote() {
        return this.note;
    }

    public List<Address> getAddresses() {
        Set<Address> set = this.addresses;
        return Arrays.asList(set.toArray(new Address[set.size()]));
    }

    private Event getEvent(Event.Type type) {
        for (Event event : this.events) {
            if (type.equals(event.getType())) {
                return event;
            }
        }
        return null;
    }
}
