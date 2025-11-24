package RimaChouchene.Find_My_Friends.location;

public interface LocationCallback  {
    void onLocationRequested(double latitude, double longitude,String sender);
    void onLocationUnavailable();
}
