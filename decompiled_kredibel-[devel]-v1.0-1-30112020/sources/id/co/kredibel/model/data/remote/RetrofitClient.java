package id.co.kredibel.model.data.remote;

import id.co.kredibel.BuildConfig;
import id.co.kredibel.model.services.GoogleServices;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* loaded from: classes2.dex */
public class RetrofitClient {
    private static Interceptor checkTokenValid = new Interceptor() { // from class: id.co.kredibel.model.data.remote.-$$Lambda$RetrofitClient$9kBR-I8oyBvF6C2HtqHRt4QVlEk
        @Override // okhttp3.Interceptor
        public final Response intercept(Interceptor.Chain chain) {
            return RetrofitClient.lambda$static$0(chain);
        }
    };
    private static Retrofit retrofit;

    static /* synthetic */ Response lambda$static$0(Interceptor.Chain chain) throws IOException {
        Request request = chain.getRequest();
        Response responseProceed = chain.proceed(request);
        if (responseProceed.code() != 401 && !responseProceed.message().contains("Token Invalid")) {
            return responseProceed;
        }
        new GoogleServices().refreshToken();
        boolean zIsSuccessful = false;
        Response responseProceed2 = responseProceed;
        for (int i = 0; !zIsSuccessful && i < 3; i++) {
            try {
                responseProceed2 = chain.proceed(request);
                zIsSuccessful = responseProceed2.isSuccessful();
            } catch (Exception unused) {
            }
        }
        return responseProceed2;
    }

    private static HttpLoggingInterceptor getInterceptor() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        httpLoggingInterceptor.level(HttpLoggingInterceptor.Level.BODY);
        return httpLoggingInterceptor;
    }

    private static OkHttpClient getOkHttpClient() {
        return new OkHttpClient.Builder().addInterceptor(getInterceptor()).addInterceptor(checkTokenValid).build();
    }

    public static Retrofit getRetrofit() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder().baseUrl(BuildConfig.SERVER_URL).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).client(getOkHttpClient()).build();
        }
        return retrofit;
    }
}
