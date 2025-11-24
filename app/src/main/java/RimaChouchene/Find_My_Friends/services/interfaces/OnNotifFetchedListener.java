package RimaChouchene.Find_My_Friends.services.interfaces;

import java.util.List;

import RimaChouchene.Find_My_Friends.model.NotifInfo;

public interface OnNotifFetchedListener {
    void onFetched(List<NotifInfo> notifList);
}

