package id.co.kredibel.view.reviews;

import id.co.kredibel.model.data.remote.response.postreview.PostReviewResponse;
import id.co.kredibel.view.base.BaseView;

/* loaded from: classes2.dex */
public interface ReviewView extends BaseView {
    void onSuccess(PostReviewResponse postReviewResponse);
}
