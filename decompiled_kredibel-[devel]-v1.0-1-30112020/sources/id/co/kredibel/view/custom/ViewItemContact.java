package id.co.kredibel.view.custom;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SpinnerAdapter;
import com.chivorn.smartmaterialspinner.SmartMaterialSpinner;
import id.co.kredibel.devel.R;
import id.co.kredibel.view.reports.OnAddRemoveContact;
import java.util.Objects;

/* loaded from: classes2.dex */
public class ViewItemContact extends RelativeLayout {
    private ImageButton btnRemove;
    private EditText edtKontak;
    private String[] idtype;
    private ViewItemContact itemContact;
    private OnAddRemoveContact onAddRemoveContact;
    private LinearLayout parentLayout;
    private SmartMaterialSpinner spinKontak;

    public ViewItemContact(Context context, OnAddRemoveContact onAddRemoveContact) {
        super(context);
        this.onAddRemoveContact = onAddRemoveContact;
        this.itemContact = this;
        inflate(context);
    }

    public ImageButton getBtnRemove() {
        return this.btnRemove;
    }

    public SmartMaterialSpinner getSpinKontak() {
        return this.spinKontak;
    }

    public EditText getEdtKontak() {
        return this.edtKontak;
    }

    void inflate(final Context context) {
        ((LayoutInflater) Objects.requireNonNull((LayoutInflater) context.getSystemService("layout_inflater"))).inflate(R.layout.layout_item_kontak_report, this);
        this.edtKontak = (EditText) findViewById(R.id.edtKontak);
        this.spinKontak = (SmartMaterialSpinner) findViewById(R.id.spinKontak);
        this.btnRemove = (ImageButton) findViewById(R.id.btnRemove);
        this.btnRemove.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.custom.-$$Lambda$ViewItemContact$5JH0h5pnlkPNJYlnwBh9vex9Zvg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$inflate$1$ViewItemContact(context, view);
            }
        });
        this.idtype = getResources().getStringArray(R.array.contact_type);
        this.spinKontak.setAdapter((SpinnerAdapter) new ArrayAdapter(context, android.R.layout.simple_spinner_dropdown_item, this.idtype));
        this.spinKontak.setSelection(0);
    }

    public /* synthetic */ void lambda$inflate$1$ViewItemContact(Context context, View view) {
        if (this.edtKontak.getText().toString().trim().length() > 0) {
            final KDialog kDialog = new KDialog(context);
            kDialog.setTitle("Hapus");
            kDialog.setMessage("Anda yakin akan menghapus\n" + this.spinKontak.getSelectedItem() + " : " + ((Object) this.edtKontak.getText()) + "? ");
            kDialog.setOkAction("Ya, Hapus.", new View.OnClickListener() { // from class: id.co.kredibel.view.custom.-$$Lambda$ViewItemContact$RmiEfA2rSLWuYgNeeuToEE75-HI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f$0.lambda$null$0$ViewItemContact(kDialog, view2);
                }
            });
            kDialog.onCancel("Batal");
            kDialog.show();
            return;
        }
        this.parentLayout = (LinearLayout) this.itemContact.getParent();
        this.parentLayout.removeView(this.itemContact);
        this.onAddRemoveContact.OnAddOrRemove();
    }

    public /* synthetic */ void lambda$null$0$ViewItemContact(KDialog kDialog, View view) {
        this.parentLayout = (LinearLayout) this.itemContact.getParent();
        this.parentLayout.removeView(this.itemContact);
        this.onAddRemoveContact.OnAddOrRemove();
        kDialog.dismiss();
    }

    public int getType() {
        return this.spinKontak.getSelectedItemPosition() + 1;
    }
}
