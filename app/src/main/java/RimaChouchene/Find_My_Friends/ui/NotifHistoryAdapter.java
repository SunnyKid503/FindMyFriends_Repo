package RimaChouchene.Find_My_Friends.ui;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import RimaChouchene.Find_My_Friends.MapsActivity;
import RimaChouchene.Find_My_Friends.R;
import RimaChouchene.Find_My_Friends.model.NotifInfo;

public class NotifHistoryAdapter extends RecyclerView.Adapter<NotifHistoryAdapter.NotifViewHolder> {

    private final List<NotifInfo> notifList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(NotifInfo notif);
    }

    public NotifHistoryAdapter(List<NotifInfo> notifList) {
        this.notifList = notifList;
    }

    public NotifHistoryAdapter(List<NotifInfo> notifList, OnItemClickListener listener) {
        this.notifList = notifList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public NotifViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_notif_history, parent, false);
        return new NotifViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotifViewHolder holder, int position) {
        NotifInfo notif = notifList.get(position);

        holder.phoneText.setText("From: " + notif.getUserPhoneNumber());
        holder.coordsText.setText("Lat: " + notif.getLatitude() + ", Lng: " + notif.getLongitude());
        holder.dateText.setText("Received: " + notif.getReceptionDate().toString());

        // ✅ Click listener to open map
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), MapsActivity.class);
            intent.putExtra("latitude", notif.getLatitude());
            intent.putExtra("longitude", notif.getLongitude());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return notifList.size();
    }

    static class NotifViewHolder extends RecyclerView.ViewHolder {
        TextView phoneText, coordsText, dateText;

        NotifViewHolder(@NonNull View itemView) {
            super(itemView);
            phoneText = itemView.findViewById(R.id.text_phone);
            coordsText = itemView.findViewById(R.id.text_coords);
            dateText = itemView.findViewById(R.id.text_date);
        }
    }
}
