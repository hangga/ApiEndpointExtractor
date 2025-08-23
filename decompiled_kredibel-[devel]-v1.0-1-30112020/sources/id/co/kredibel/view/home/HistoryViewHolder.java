package id.co.kredibel.view.home;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import id.co.kredibel.devel.R;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.utils.Utils;
import id.co.kredibel.view.phone.PhoneActivity;
import id.co.kredibel.view.rekening.RekeningActivity;

/* loaded from: classes2.dex */
public class HistoryViewHolder extends RecyclerView.ViewHolder {
    private TextView txtNumber;
    private int type;
    private View view;

    public HistoryViewHolder(View view, int i) {
        super(view);
        this.type = i;
        Utils.log("CEK-type:CONSTRUCT:" + i);
        this.view = view;
        this.txtNumber = (TextView) view.findViewById(R.id.txtNumber);
    }

    public void bind(final String str) {
        this.txtNumber.setText(str);
        this.view.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.home.-$$Lambda$HistoryViewHolder$MuDgo4ObeIPRrzxSfQZc9gxwzwk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$bind$0$HistoryViewHolder(str, view);
            }
        });
    }

    public /* synthetic */ void lambda$bind$0$HistoryViewHolder(String str, View view) {
        Utils.log("CEK-type:BIND:" + this.type);
        Intent intent = new Intent(view.getContext(), (Class<?>) (this.type == Prop.PHONE ? PhoneActivity.class : RekeningActivity.class));
        intent.putExtra("phone", str);
        intent.putExtra("norek", str);
        view.getContext().startActivity(intent);
    }
}
