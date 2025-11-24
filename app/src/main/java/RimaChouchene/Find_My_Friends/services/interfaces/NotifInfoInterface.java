package RimaChouchene.Find_My_Friends.services.interfaces;

import android.telecom.Call;

import java.util.List;

import RimaChouchene.Find_My_Friends.model.NotifInfo;

public interface NotifInfoInterface {
    List<NotifInfo> getAll(OnNotifFetchedListener listener);
    List<NotifInfo> getForPhoneNumber(String phoneNumber);

}
