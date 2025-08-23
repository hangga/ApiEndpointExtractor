package id.co.kredibel.view.reports;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import butterknife.internal.Utils;
import com.chivorn.smartmaterialspinner.SmartMaterialSpinner;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.co.kredibel.devel.R;
import id.co.kredibel.view.base.BaseActionActivity_ViewBinding;

/* loaded from: classes2.dex */
public class PostReportActivity_ViewBinding extends BaseActionActivity_ViewBinding {
    private PostReportActivity target;

    public PostReportActivity_ViewBinding(PostReportActivity postReportActivity) {
        this(postReportActivity, postReportActivity.getWindow().getDecorView());
    }

    public PostReportActivity_ViewBinding(PostReportActivity postReportActivity, View view) {
        super(postReportActivity, view);
        this.target = postReportActivity;
        postReportActivity.progressBar = (ProgressBar) Utils.findRequiredViewAsType(view, R.id.progressBar, "field 'progressBar'", ProgressBar.class);
        postReportActivity.subtileTop = (TextView) Utils.findRequiredViewAsType(view, R.id.subtileTop, "field 'subtileTop'", TextView.class);
        postReportActivity.lblSubtileKontak = (TextView) Utils.findRequiredViewAsType(view, R.id.lblSubtileKontak, "field 'lblSubtileKontak'", TextView.class);
        postReportActivity.postContainer = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.postContainer, "field 'postContainer'", LinearLayout.class);
        postReportActivity.containerKontak = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.containerKontak, "field 'containerKontak'", LinearLayout.class);
        postReportActivity.btnAddContact = (Button) Utils.findRequiredViewAsType(view, R.id.btnAddContact, "field 'btnAddContact'", Button.class);
        postReportActivity.containerBukti = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.containerBukti, "field 'containerBukti'", LinearLayout.class);
        postReportActivity.imgAddImage = (ImageView) Utils.findRequiredViewAsType(view, R.id.imgAddImage, "field 'imgAddImage'", ImageView.class);
        postReportActivity.txtChooseFile = (TextView) Utils.findRequiredViewAsType(view, R.id.txtChooseFile, "field 'txtChooseFile'", TextView.class);
        postReportActivity.spinbank = (SmartMaterialSpinner) Utils.findRequiredViewAsType(view, R.id.spinbank, "field 'spinbank'", SmartMaterialSpinner.class);
        postReportActivity.spinIdentitas = (SmartMaterialSpinner) Utils.findRequiredViewAsType(view, R.id.spinIdentitas, "field 'spinIdentitas'", SmartMaterialSpinner.class);
        postReportActivity.spinPlatform = (SmartMaterialSpinner) Utils.findRequiredViewAsType(view, R.id.spinPlatform, "field 'spinPlatform'", SmartMaterialSpinner.class);
        postReportActivity.spinProduk = (SmartMaterialSpinner) Utils.findRequiredViewAsType(view, R.id.spinProduk, "field 'spinProduk'", SmartMaterialSpinner.class);
        postReportActivity.layoutNama = (TextInputLayout) Utils.findRequiredViewAsType(view, R.id.layoutNama, "field 'layoutNama'", TextInputLayout.class);
        postReportActivity.layoutNorek = (TextInputLayout) Utils.findRequiredViewAsType(view, R.id.layoutNorek, "field 'layoutNorek'", TextInputLayout.class);
        postReportActivity.edtLoss = (EditText) Utils.findRequiredViewAsType(view, R.id.edtLoss, "field 'edtLoss'", EditText.class);
        postReportActivity.edtNorek = (EditText) Utils.findRequiredViewAsType(view, R.id.edtNorek, "field 'edtNorek'", EditText.class);
        postReportActivity.edtNama = (TextInputEditText) Utils.findRequiredViewAsType(view, R.id.edtNama, "field 'edtNama'", TextInputEditText.class);
        postReportActivity.edtNamaPelapor = (TextInputEditText) Utils.findRequiredViewAsType(view, R.id.edtNamaPelapor, "field 'edtNamaPelapor'", TextInputEditText.class);
        postReportActivity.edtNoIdentitas = (TextInputEditText) Utils.findRequiredViewAsType(view, R.id.edtNoIdentitas, "field 'edtNoIdentitas'", TextInputEditText.class);
        postReportActivity.edtKronologi = (EditText) Utils.findRequiredViewAsType(view, R.id.edtKronologi, "field 'edtKronologi'", EditText.class);
        postReportActivity.btnSendReport = (Button) Utils.findRequiredViewAsType(view, R.id.btnSendReport, "field 'btnSendReport'", Button.class);
    }

    @Override // id.co.kredibel.view.base.BaseActionActivity_ViewBinding, butterknife.Unbinder
    public void unbind() {
        PostReportActivity postReportActivity = this.target;
        if (postReportActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        postReportActivity.progressBar = null;
        postReportActivity.subtileTop = null;
        postReportActivity.lblSubtileKontak = null;
        postReportActivity.postContainer = null;
        postReportActivity.containerKontak = null;
        postReportActivity.btnAddContact = null;
        postReportActivity.containerBukti = null;
        postReportActivity.imgAddImage = null;
        postReportActivity.txtChooseFile = null;
        postReportActivity.spinbank = null;
        postReportActivity.spinIdentitas = null;
        postReportActivity.spinPlatform = null;
        postReportActivity.spinProduk = null;
        postReportActivity.layoutNama = null;
        postReportActivity.layoutNorek = null;
        postReportActivity.edtLoss = null;
        postReportActivity.edtNorek = null;
        postReportActivity.edtNama = null;
        postReportActivity.edtNamaPelapor = null;
        postReportActivity.edtNoIdentitas = null;
        postReportActivity.edtKronologi = null;
        postReportActivity.btnSendReport = null;
        super.unbind();
    }
}
