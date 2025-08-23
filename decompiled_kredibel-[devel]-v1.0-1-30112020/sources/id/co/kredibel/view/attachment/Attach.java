package id.co.kredibel.view.attachment;

import android.content.Context;
import id.co.kredibel.model.data.remote.response.image.ImageResponse;
import id.co.kredibel.model.parcels.User;
import id.co.kredibel.model.services.Session;
import java.io.File;
import java.util.Objects;

/* loaded from: classes2.dex */
public class Attach implements AttachmentView {
    private AttachmentPresenter attachmentPresenter;
    private final Context context;
    private OnUploadSuccess onUploadSuccess;

    public interface OnUploadSuccess {
        void OnUpload(String str);
    }

    @Override // id.co.kredibel.view.attachment.AttachmentView
    public void onDeleteSuccess() {
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onError(String str) {
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onProgress(boolean z) {
    }

    public Attach(Context context) {
        this.context = context;
    }

    public void upload(File file, OnUploadSuccess onUploadSuccess) {
        this.onUploadSuccess = onUploadSuccess;
        if (this.attachmentPresenter == null) {
            this.attachmentPresenter = new AttachmentPresenter(this);
        }
        this.attachmentPresenter.uploadImage(this.context, ((User) Objects.requireNonNull(Session.getUser())).getToken(), file);
    }

    @Override // id.co.kredibel.view.attachment.AttachmentView
    public void onUploadSuccess(ImageResponse imageResponse) {
        if (imageResponse != null) {
            this.onUploadSuccess.OnUpload(imageResponse.getData().getFilename());
        }
    }
}
