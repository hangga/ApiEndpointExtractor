package id.co.kredibel.view.reviews;

import id.co.kredibel.model.data.remote.ApiInterface;
import id.co.kredibel.model.data.remote.RetrofitClient;
import id.co.kredibel.model.data.remote.body.PostReviewBody;
import id.co.kredibel.model.data.remote.response.postreview.PostReviewResponse;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.view.base.BasePresenter;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

/* loaded from: classes2.dex */
public class ReviewPresenter implements BasePresenter<ReviewView> {
    private ApiInterface apiInterface;
    private ReviewView reviewView;

    public ReviewPresenter(ReviewView reviewView) {
        this.reviewView = reviewView;
        if (this.apiInterface == null) {
            this.apiInterface = (ApiInterface) RetrofitClient.getRetrofit().create(ApiInterface.class);
        }
    }

    public void postReview(int i, String str, String str2, String str3, String str4, int i2, List<String> list) {
        this.reviewView.onProgress(true);
        PostReviewBody postReviewBody = new PostReviewBody();
        postReviewBody.setToken(str);
        if (i == Prop.BANK) {
            postReviewBody.setBankAccount(str2);
        } else {
            postReviewBody.setPhoneNumber(str2);
            postReviewBody.setBankAccount(str2);
        }
        postReviewBody.setTitle(str3);
        postReviewBody.setReview(str4);
        postReviewBody.setRating(i2);
        postReviewBody.setAttachment(list);
        this.apiInterface.postReview(postReviewBody).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PostReviewResponse>() { // from class: id.co.kredibel.view.reviews.ReviewPresenter.1
            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public void onNext(PostReviewResponse postReviewResponse) {
                ReviewPresenter.this.reviewView.onProgress(false);
                ReviewPresenter.this.reviewView.onSuccess(postReviewResponse);
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                ReviewPresenter.this.reviewView.onProgress(false);
                ReviewPresenter.this.reviewView.onError(th.getMessage());
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                ReviewPresenter.this.reviewView.onProgress(false);
            }
        });
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onAttach(ReviewView reviewView) {
        this.reviewView = reviewView;
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onDetach() {
        this.reviewView = null;
    }
}
