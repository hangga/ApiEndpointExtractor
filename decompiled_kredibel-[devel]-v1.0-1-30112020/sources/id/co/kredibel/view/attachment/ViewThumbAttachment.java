package id.co.kredibel.view.attachment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bumptech.glide.Glide;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.response.image.ImageResponse;
import id.co.kredibel.model.parcels.User;
import id.co.kredibel.model.services.Session;
import id.co.kredibel.view.custom.KDialog;
import java.io.File;
import java.util.Objects;

/* loaded from: classes2.dex */
public class ViewThumbAttachment extends RelativeLayout implements AttachmentView {
    private AttachmentPresenter attachmentPresenter;
    private Context context;
    private File file;
    private ImageResponse imageResponse;
    private ImageView imgThumb;
    private OnRemoveAction onRemove;
    private ProgressBar progressUpload;
    private TextView txtFile;
    private ViewThumbAttachment viewThumbAttachment;

    public interface OnRemoveAction {
        void onRemoved();
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
    }

    public ViewThumbAttachment(Context context) {
        super(context);
        inflate(context);
    }

    public ViewThumbAttachment(File file, Context context, OnRemoveAction onRemoveAction) {
        super(context);
        this.onRemove = onRemoveAction;
        inflate(context);
        setFile(file);
    }

    public ImageResponse getImageResponse() {
        return this.imageResponse;
    }

    public void setFile(File file) {
        this.file = file;
        Glide.with(this.context).load(file).into(this.imgThumb);
        if (this.attachmentPresenter == null) {
            this.attachmentPresenter = new AttachmentPresenter(this);
        }
        this.attachmentPresenter.uploadImage(this.context, ((User) Objects.requireNonNull(Session.getUser())).getToken(), file);
    }

    private void inflate(final Context context) {
        this.context = context;
        this.viewThumbAttachment = this;
        ((LayoutInflater) Objects.requireNonNull((LayoutInflater) context.getSystemService("layout_inflater"))).inflate(R.layout.layout_thumb_bukti, this);
        ImageView imageView = (ImageView) findViewById(R.id.imgDelete);
        this.imgThumb = (ImageView) findViewById(R.id.imgThumb);
        this.txtFile = (TextView) findViewById(R.id.txtFile);
        this.progressUpload = (ProgressBar) findViewById(R.id.progressUpload);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.attachment.-$$Lambda$ViewThumbAttachment$g2TOnSiinpoV1iUVoKcDdXh57mI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$inflate$1$ViewThumbAttachment(context, view);
            }
        });
    }

    public /* synthetic */ void lambda$inflate$1$ViewThumbAttachment(final Context context, View view) {
        final KDialog kDialog = new KDialog(context);
        kDialog.setTitle("Hapus");
        kDialog.setMessage("Anda yakin akan menghapus " + this.file.getName() + "? ");
        kDialog.setOkAction("Ya, Hapus.", new View.OnClickListener() { // from class: id.co.kredibel.view.attachment.-$$Lambda$ViewThumbAttachment$z6G4QCS6bEDVb8nRfu8ySyCalFc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$null$0$ViewThumbAttachment(context, kDialog, view2);
            }
        });
        kDialog.onCancel("Batal");
        kDialog.show();
    }

    public /* synthetic */ void lambda$null$0$ViewThumbAttachment(Context context, KDialog kDialog, View view) {
        this.attachmentPresenter.deleteImage(context, ((User) Objects.requireNonNull(Session.getUser())).getToken(), this.imageResponse);
        this.txtFile.setText(R.string.deleting);
        kDialog.dismiss();
    }

    @Override // id.co.kredibel.view.attachment.AttachmentView
    public void onUploadSuccess(ImageResponse imageResponse) {
        this.imageResponse = imageResponse;
    }

    @Override // id.co.kredibel.view.attachment.AttachmentView
    public void onDeleteSuccess() {
        ((LinearLayout) this.viewThumbAttachment.getParent()).removeView(this.viewThumbAttachment);
        this.onRemove.onRemoved();
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onProgress(boolean z) {
        this.progressUpload.setVisibility(z ? 0 : 8);
        this.txtFile.setText(z ? this.context.getString(R.string.uploading) : this.file.getName());
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onError(String str) {
        Toast.makeText(this.context, str, 0).show();
    }
}
