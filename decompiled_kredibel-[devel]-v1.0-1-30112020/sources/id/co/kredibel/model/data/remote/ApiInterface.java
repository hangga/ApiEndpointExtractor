package id.co.kredibel.model.data.remote;

import id.co.kredibel.model.data.remote.body.PostReviewBody;
import id.co.kredibel.model.data.remote.body.ReportBody;
import id.co.kredibel.model.data.remote.response.SimpleResponse;
import id.co.kredibel.model.data.remote.response.bank.CheckRekResponse;
import id.co.kredibel.model.data.remote.response.image.ImageResponse;
import id.co.kredibel.model.data.remote.response.phone.CheckNumberResponse;
import id.co.kredibel.model.data.remote.response.postreview.PostReviewResponse;
import id.co.kredibel.model.data.remote.response.reportform.ReportForm;
import io.reactivex.Observable;
import io.reactivex.Single;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.HTTP;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface ApiInterface {
    @GET("check")
    Single<CheckNumberResponse> checkPhone(@Query("token") String str, @Query("phoneNumber") String str2);

    @GET("account")
    Single<CheckRekResponse> checkRek(@Query("token") String str, @Query("bankAccount") String str2);

    @GET("spam/me")
    Single<SimpleResponse> checkSpamMe(@Query("token") String str, @Query("phoneNumber") String str2);

    @POST("connect")
    Observable<Response<Void>> connect(@Query("token") String str, @Query("email") String str2, @Query("password") String str3);

    @HTTP(hasBody = true, method = "DELETE", path = "image")
    Observable<Response<Void>> deleteImage(@Query("token") String str, @Body ImageResponse imageResponse);

    @GET("report/form")
    Observable<ReportForm> getFormBank();

    @GET("report/phone/form")
    Observable<ReportForm> getFormPhone();

    @POST("image")
    @Multipart
    Observable<ImageResponse> postImage(@Part("token") RequestBody requestBody, @Part MultipartBody.Part part);

    @POST("report")
    Observable<SimpleResponse> postReportBank(@Query("token") String str, @Body ReportBody reportBody);

    @POST("report/phone")
    Observable<SimpleResponse> postReportPhone(@Query("token") String str, @Body ReportBody reportBody);

    @POST("review")
    Observable<PostReviewResponse> postReview(@Body PostReviewBody postReviewBody);
}
