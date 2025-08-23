package id.co.kredibel.view.contact;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.github.tamir7.contacts.Contact;
import de.hdodenhof.circleimageview.CircleImageView;
import id.co.kredibel.devel.R;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.utils.Utils;
import id.co.kredibel.view.phone.PhoneActivity;

/* loaded from: classes2.dex */
public class ContactViewHolder extends RecyclerView.ViewHolder {
    CircleImageView imgAvatarItem;
    TextView imgContactAvatar;
    TextView txtContactNUmber;
    TextView txtContactName;
    View view;

    public ContactViewHolder(View view) {
        super(view);
        this.view = view;
        this.imgContactAvatar = (TextView) view.findViewById(R.id.imgContactAvatar);
        this.txtContactNUmber = (TextView) view.findViewById(R.id.txtContactNUmber);
        this.txtContactName = (TextView) view.findViewById(R.id.txtContactName);
        this.imgAvatarItem = (CircleImageView) view.findViewById(R.id.imgAvatarItem);
    }

    public void bind(final Contact contact) {
        Utils.log("CEK-DISPLAY-NAME:bind():" + contact.getDisplayName());
        try {
            if (contact.getPhotoUri() != null && contact.getPhotoUri().length() > 0) {
                Glide.with(this.view.getContext()).load(contact.getPhotoUri()).into(this.imgAvatarItem);
                this.imgContactAvatar.setVisibility(4);
            } else {
                String strSubstring = (contact.getDisplayName() == null || contact.getDisplayName().length() <= 0) ? "" : contact.getDisplayName().substring(0, 1);
                this.imgContactAvatar.setVisibility(0);
                this.imgContactAvatar.setText(strSubstring);
            }
            this.txtContactNUmber.setText(contact.getPhoneNumbers().get(0).getNumber());
        } catch (Exception unused) {
        }
        this.txtContactName.setText(contact.getDisplayName());
        this.view.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.contact.-$$Lambda$ContactViewHolder$8S4IkxS84tD1d3q8lWm-yqJ0-z8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactViewHolder.lambda$bind$0(contact, view);
            }
        });
    }

    static /* synthetic */ void lambda$bind$0(Contact contact, View view) {
        Intent intent = new Intent();
        intent.setClass(view.getContext(), PhoneActivity.class);
        intent.putExtra(Prop.PHONE_NUMBER, contact.getPhoneNumbers().size() > 0 ? contact.getPhoneNumbers().get(0).getNumber() : "");
        intent.putExtra(Prop.PHOTO_URL, contact.getPhotoUri());
        intent.putExtra(Prop.DISPLAY_NAME, contact.getDisplayName());
        view.getContext().startActivity(intent);
    }
}
