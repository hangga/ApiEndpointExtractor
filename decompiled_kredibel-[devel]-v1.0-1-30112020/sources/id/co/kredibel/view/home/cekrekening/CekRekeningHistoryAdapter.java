package id.co.kredibel.view.home.cekrekening;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.local.EntityBankHistory;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.view.home.HistoryViewHolder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CekRekeningHistoryAdapter extends RecyclerView.Adapter<HistoryViewHolder> {
    private List<EntityBankHistory> bankHistories = new ArrayList();

    void setBankHistories(List<EntityBankHistory> list) {
        this.bankHistories = list;
        notifyDataSetChanged();
    }

    void addItem(EntityBankHistory entityBankHistory) {
        this.bankHistories.add(entityBankHistory);
        notifyDataSetChanged();
    }

    CekRekeningHistoryAdapter(List<EntityBankHistory> list) {
        this.bankHistories.addAll(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public HistoryViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new HistoryViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_history, viewGroup, false), Prop.BANK);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(HistoryViewHolder historyViewHolder, int i) {
        historyViewHolder.bind(this.bankHistories.get(i).getBankAccount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.bankHistories.size();
    }
}
