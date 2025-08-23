package id.co.kredibel.view.attachment;

import android.content.Context;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.ApiInterface;
import id.co.kredibel.model.data.remote.RetrofitClient;
import id.co.kredibel.model.data.remote.response.image.ImageResponse;
import id.co.kredibel.utils.NetworkUtils;
import id.co.kredibel.view.base.BasePresenter;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Response;

/* loaded from: classes2.dex */
public class AttachmentPresenter implements BasePresenter<AttachmentView> {
    private ApiInterface apiInterface;
    private AttachmentView attachmentView;

    AttachmentPresenter(AttachmentView attachmentView) {
        this.attachmentView = attachmentView;
        if (this.apiInterface == null) {
            this.apiInterface = (ApiInterface) RetrofitClient.getRetrofit().create(ApiInterface.class);
        }
    }

    void deleteImage(Context context, String str, ImageResponse imageResponse) {
        this.attachmentView.onProgress(true);
        if (!NetworkUtils.isConnectedFast(context)) {
            this.attachmentView.onProgress(false);
            this.attachmentView.onError(context.getString(R.string.error_connection));
        } else {
            this.apiInterface.deleteImage(str, imageResponse).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Response<Void>>() { // from class: id.co.kredibel.view.attachment.AttachmentPresenter.1
                @Override // io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.Observer
                public void onNext(Response<Void> response) {
                    AttachmentPresenter.this.attachmentView.onProgress(false);
                    AttachmentPresenter.this.attachmentView.onDeleteSuccess();
                }

                @Override // io.reactivex.Observer
                public void onError(Throwable th) {
                    AttachmentPresenter.this.attachmentView.onProgress(false);
                    AttachmentPresenter.this.attachmentView.onError(th.getMessage());
                }

                @Override // io.reactivex.Observer
                public void onComplete() {
                    AttachmentPresenter.this.attachmentView.onProgress(false);
                }
            });
        }
    }

    void uploadImage(Context context, String str, File file) {
        this.attachmentView.onProgress(true);
        if (!NetworkUtils.isConnectedFast(context)) {
            this.attachmentView.onProgress(false);
            this.attachmentView.onError(context.getString(R.string.error_connection));
        } else {
            MultipartBody.Part partCreateFormData = MultipartBody.Part.createFormData("file", file.getPath(), RequestBody.create(file, MediaType.parse("image/*")));
            this.apiInterface.postImage(RequestBody.create(str, MediaType.parse("text")), partCreateFormData).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<ImageResponse>() { // from class: id.co.kredibel.view.attachment.AttachmentPresenter.2
                @Override // io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.Observer
                public void onNext(ImageResponse imageResponse) {
                    AttachmentPresenter.this.attachmentView.onUploadSuccess(imageResponse);
                    AttachmentPresenter.this.attachmentView.onProgress(false);
                }

                @Override // io.reactivex.Observer
                public void onError(Throwable th) {
                    AttachmentPresenter.this.attachmentView.onProgress(false);
                    AttachmentPresenter.this.attachmentView.onError(th.getMessage());
                }

                @Override // io.reactivex.Observer
                public void onComplete() {
                    AttachmentPresenter.this.attachmentView.onProgress(false);
                }
            });
        }
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onAttach(AttachmentView attachmentView) {
        this.attachmentView = attachmentView;
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onDetach() {
        this.attachmentView = null;
    }
}
