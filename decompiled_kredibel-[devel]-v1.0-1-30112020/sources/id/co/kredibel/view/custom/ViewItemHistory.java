package id.co.kredibel.view.custom;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import id.co.kredibel.devel.R;
import id.co.kredibel.view.phone.PhoneActivity;
import id.co.kredibel.view.rekening.RekeningActivity;
import java.util.Objects;

/* loaded from: classes2.dex */
public class ViewItemHistory extends RelativeLayout {
    public static int BANK = 1;
    public static int PHONE;
    private TextView txtNumber;
    private int type;

    public TextView getTxtNumber() {
        return this.txtNumber;
    }

    public ViewItemHistory(final Context context, final String str, final int i) {
        super(context);
        this.type = i;
        inflate(context);
        setNumber(str);
        setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.custom.-$$Lambda$ViewItemHistory$MiDmUZY8L_9ddhw_ofd5abXA2Fw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$new$0$ViewItemHistory(i, context, str, view);
            }
        });
    }

    public /* synthetic */ void lambda$new$0$ViewItemHistory(int i, Context context, String str, View view) {
        if (i == PHONE) {
            Intent intent = new Intent(context, (Class<?>) PhoneActivity.class);
            intent.putExtra("phone", str);
            ((Context) Objects.requireNonNull(getContext())).startActivity(intent);
        } else if (i == BANK) {
            Intent intent2 = new Intent(getContext(), (Class<?>) RekeningActivity.class);
            intent2.putExtra("norek", str);
            ((Context) Objects.requireNonNull(getContext())).startActivity(intent2);
        }
    }

    public void setNumber(String str) {
        this.txtNumber.setText(str);
    }

    void inflate(Context context) {
        ((LayoutInflater) Objects.requireNonNull((LayoutInflater) context.getSystemService("layout_inflater"))).inflate(R.layout.layout_item_history, this);
        this.txtNumber = (TextView) findViewById(R.id.txtNumber);
    }
}
