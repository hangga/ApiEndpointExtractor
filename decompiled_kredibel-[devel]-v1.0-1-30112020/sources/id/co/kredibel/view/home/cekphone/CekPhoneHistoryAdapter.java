package id.co.kredibel.view.home.cekphone;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.local.EntityPhoneHistory;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.view.home.HistoryViewHolder;
import java.util.List;

/* loaded from: classes2.dex */
public class CekPhoneHistoryAdapter extends RecyclerView.Adapter<HistoryViewHolder> {
    private Context context;
    private List<EntityPhoneHistory> phoneHistories;

    CekPhoneHistoryAdapter(Context context, List<EntityPhoneHistory> list) {
        this.context = context;
        this.phoneHistories = list;
    }

    void addItem(EntityPhoneHistory entityPhoneHistory) {
        this.phoneHistories.add(entityPhoneHistory);
        notifyDataSetChanged();
    }

    void setPhoneHistories(List<EntityPhoneHistory> list) {
        this.phoneHistories = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public HistoryViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new HistoryViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_history, viewGroup, false), Prop.PHONE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(HistoryViewHolder historyViewHolder, int i) {
        historyViewHolder.bind(this.phoneHistories.get(i).getPhoneNumber());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.phoneHistories.size();
    }
}
