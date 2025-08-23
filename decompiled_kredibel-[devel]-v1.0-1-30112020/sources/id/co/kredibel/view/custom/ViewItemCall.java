package id.co.kredibel.view.custom;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wickerlabs.logmanager.interfaces.CallLogObject;
import id.co.kredibel.devel.R;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.utils.Utils;
import id.co.kredibel.view.phone.PhoneActivity;
import java.text.DateFormat;
import java.util.Date;
import java.util.Objects;

/* loaded from: classes2.dex */
public class ViewItemCall extends RelativeLayout {
    ImageView imgCallType;
    TextView imgContactPhoto;
    private final Context myContext;
    TextView txtCallTime;
    TextView txtCallType;
    TextView txtContactName;

    public ViewItemCall(Context context, CallLogObject callLogObject) {
        super(context);
        this.myContext = context;
        inflate(context);
        setCallLogObject(callLogObject);
    }

    public void setCallLogObject(final CallLogObject callLogObject) {
        this.txtContactName.setText(callLogObject.getContactName());
        this.imgContactPhoto.setText(callLogObject.getContactName().substring(0, 1));
        Utils.log("TIPENYA:" + callLogObject.getType());
        int type = callLogObject.getType();
        if (type == 1) {
            this.imgCallType.setImageResource(R.mipmap.ic_call_incoming);
            this.txtCallType.setText(R.string.incoming_call);
        } else if (type == 2) {
            this.imgCallType.setImageResource(R.mipmap.ic_call_outgoing);
            this.txtCallType.setText(R.string.outgoing_call);
        } else if (type == 3) {
            this.imgCallType.setImageResource(R.mipmap.ic_call_missed);
            this.txtCallType.setText(R.string.missed_call);
        }
        this.txtCallTime.setText(DateFormat.getDateTimeInstance(0, 3).format(new Date(callLogObject.getDate())));
        setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.custom.-$$Lambda$ViewItemCall$FlrYC38ChGGwyDUl-MQC_tAi_Sk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$setCallLogObject$0$ViewItemCall(callLogObject, view);
            }
        });
    }

    public /* synthetic */ void lambda$setCallLogObject$0$ViewItemCall(CallLogObject callLogObject, View view) {
        Intent intent = new Intent(this.myContext, (Class<?>) PhoneActivity.class);
        intent.putExtra(Prop.PHONE_NUMBER, callLogObject.getNumber());
        intent.putExtra(Prop.DISPLAY_NAME, callLogObject.getContactName());
        ((Context) Objects.requireNonNull(this.myContext)).startActivity(intent);
    }

    void inflate(Context context) {
        ((LayoutInflater) Objects.requireNonNull((LayoutInflater) context.getSystemService("layout_inflater"))).inflate(R.layout.layout_item_call_log, this);
        this.imgContactPhoto = (TextView) findViewById(R.id.imgContactAvatar);
        this.txtContactName = (TextView) findViewById(R.id.txtContactName);
        this.txtCallType = (TextView) findViewById(R.id.txtCallType);
        this.txtCallTime = (TextView) findViewById(R.id.txtCallTime);
        this.imgCallType = (ImageView) findViewById(R.id.imgCallType);
    }
}
