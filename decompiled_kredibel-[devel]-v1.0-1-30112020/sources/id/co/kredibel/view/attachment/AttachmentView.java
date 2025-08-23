package id.co.kredibel.view.attachment;

import id.co.kredibel.model.data.remote.response.image.ImageResponse;
import id.co.kredibel.view.base.BaseView;

/* loaded from: classes2.dex */
public interface AttachmentView extends BaseView {
    void onDeleteSuccess();

    void onUploadSuccess(ImageResponse imageResponse);
}
