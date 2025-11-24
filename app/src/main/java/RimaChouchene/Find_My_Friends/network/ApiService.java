package RimaChouchene.Find_My_Friends.network;

import RimaChouchene.Find_My_Friends.model.NotifInfo;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import java.util.List;

public interface ApiService {

    @POST("notifinfo")
    Call<Void> sendNotifInfo(@Body NotifInfo notifInfo);

    @GET("notifinfo")
    Call<List<NotifInfo>> getAllNotifInfo();

    @GET("notifinfo/{phone}")
    Call<List<NotifInfo>> getNotifInfoByUser(@Path("phone") String phone);
}

