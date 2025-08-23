package id.co.kredibel.view.custom;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import id.co.kredibel.devel.R;
import java.util.Objects;

/* loaded from: classes2.dex */
public class KDialog extends Dialog {
    private Button btnCancel;
    private Button btnOk;
    private TextView txtMessage;
    private TextView txtTitle;

    public KDialog(Context context) {
        super(context);
        requestWindowFeature(1);
        ((Window) Objects.requireNonNull(getWindow())).setBackgroundDrawable(new ColorDrawable(0));
        setContentView(R.layout.layout_dialog);
        setCancelable(true);
        this.txtTitle = (TextView) findViewById(R.id.txtTitle);
        this.txtMessage = (TextView) findViewById(R.id.txtMessage);
        this.btnOk = (Button) findViewById(R.id.btnOk);
        this.btnCancel = (Button) findViewById(R.id.btnCancel);
    }

    public void setTitle(String str) {
        this.txtTitle.setText(str);
    }

    public void setMessage(String str) {
        this.txtMessage.setText(str);
    }

    public void setOkAction(String str, View.OnClickListener onClickListener) {
        this.btnOk.setText(str);
        this.btnOk.setOnClickListener(onClickListener);
    }

    public void onCancel(String str) {
        this.btnCancel.setText(str);
        this.btnCancel.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.custom.-$$Lambda$KDialog$cLwzbJyZcLbOhJtjYGQd3Z2mcKE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCancel$0$KDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$onCancel$0$KDialog(View view) {
        dismiss();
    }
}
