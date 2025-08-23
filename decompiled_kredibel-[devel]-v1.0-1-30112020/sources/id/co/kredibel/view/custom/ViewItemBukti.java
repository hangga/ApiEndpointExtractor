package id.co.kredibel.view.custom;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import id.co.kredibel.devel.R;
import java.io.File;
import java.util.Objects;

/* loaded from: classes2.dex */
public class ViewItemBukti extends RelativeLayout {
    File file;
    private ImageView imgAddAction;
    private ImageView imgDelAction;
    private ProgressBar progressUpload;
    private TextView txtFileName;
    private ViewItemBukti viewItemBukti;

    public ViewItemBukti(File file, Context context) {
        super(context);
        inflate(context);
        this.viewItemBukti = this;
        setFile(file);
    }

    public ViewItemBukti(Context context) {
        super(context);
        this.viewItemBukti = this;
        inflate(context);
    }

    public File getFile() {
        return this.file;
    }

    public void setFile(File file) {
        this.file = file;
        this.txtFileName.setText(file.getName());
        this.imgDelAction.setVisibility(0);
    }

    public TextView getTxtFileName() {
        return this.txtFileName;
    }

    public ProgressBar getProgressUpload() {
        return this.progressUpload;
    }

    public ImageView getImgAddAction() {
        return this.imgAddAction;
    }

    void inflate(final Context context) {
        ((LayoutInflater) Objects.requireNonNull((LayoutInflater) context.getSystemService("layout_inflater"))).inflate(R.layout.layout_item_bukti, this);
        this.txtFileName = (TextView) findViewById(R.id.txtFileName);
        this.progressUpload = (ProgressBar) findViewById(R.id.progressUpload);
        this.imgAddAction = (ImageView) findViewById(R.id.imgAddAction);
        this.imgDelAction = (ImageView) findViewById(R.id.imgDelAction);
        setClickable(true);
        this.imgDelAction.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.custom.-$$Lambda$ViewItemBukti$GQlmaWdcizGcKnS3CQiaIamWcSg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$inflate$0$ViewItemBukti(context, view);
            }
        });
    }

    public /* synthetic */ void lambda$inflate$0$ViewItemBukti(Context context, View view) {
        final KDialog kDialog = new KDialog(context);
        kDialog.setTitle("Hapus");
        kDialog.setMessage("Anda yakin akan menghapus " + this.file.getName() + "? ");
        kDialog.setOkAction("Ya, Hapus.", new View.OnClickListener() { // from class: id.co.kredibel.view.custom.ViewItemBukti.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (((LinearLayout) ViewItemBukti.this.viewItemBukti.getParent()).getChildCount() > 1) {
                    ((LinearLayout) ViewItemBukti.this.viewItemBukti.getParent()).removeView(ViewItemBukti.this.viewItemBukti);
                } else {
                    ViewItemBukti viewItemBukti = ViewItemBukti.this;
                    viewItemBukti.file = null;
                    viewItemBukti.txtFileName.setText(R.string.label_pilih_file);
                    ViewItemBukti.this.imgDelAction.setVisibility(8);
                }
                kDialog.dismiss();
            }
        });
        kDialog.onCancel("Batal");
        kDialog.show();
    }
}
