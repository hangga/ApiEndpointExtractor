package id.co.kredibel.view.reports;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.chivorn.smartmaterialspinner.SmartMaterialSpinner;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.body.ReportBody;
import id.co.kredibel.model.data.remote.response.reportform.ReportForm;
import id.co.kredibel.model.services.Session;
import id.co.kredibel.utils.FileCompressor;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.utils.Utils;
import id.co.kredibel.view.attachment.ViewThumbAttachment;
import id.co.kredibel.view.base.BaseActionActivity;
import id.co.kredibel.view.custom.ViewItemContact;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class PostReportActivity extends BaseActionActivity implements ReportView {
    private List<String> bankCodes;
    private List<String> bankList;
    String bankName;

    @BindView(R.id.btnAddContact)
    Button btnAddContact;

    @BindView(R.id.btnSendReport)
    Button btnSendReport;

    @BindView(R.id.containerBukti)
    LinearLayout containerBukti;

    @BindView(R.id.containerKontak)
    LinearLayout containerKontak;

    @BindView(R.id.edtKronologi)
    EditText edtKronologi;

    @BindView(R.id.edtLoss)
    EditText edtLoss;

    @BindView(R.id.edtNama)
    TextInputEditText edtNama;

    @BindView(R.id.edtNamaPelapor)
    TextInputEditText edtNamaPelapor;

    @BindView(R.id.edtNoIdentitas)
    TextInputEditText edtNoIdentitas;

    @BindView(R.id.edtNorek)
    EditText edtNorek;

    @BindView(R.id.imgAddImage)
    ImageView imgAddImage;

    @BindView(R.id.layoutNama)
    TextInputLayout layoutNama;

    @BindView(R.id.layoutNorek)
    TextInputLayout layoutNorek;

    @BindView(R.id.lblSubtileKontak)
    TextView lblSubtileKontak;
    String nama;
    String nomor;

    @BindView(R.id.postContainer)
    LinearLayout postContainer;

    @BindView(R.id.progressBar)
    ProgressBar progressBar;
    private ReportPresenter reportPresenter;

    @BindView(R.id.spinIdentitas)
    SmartMaterialSpinner spinIdentitas;

    @BindView(R.id.spinPlatform)
    SmartMaterialSpinner spinPlatform;

    @BindView(R.id.spinProduk)
    SmartMaterialSpinner spinProduk;

    @BindView(R.id.spinbank)
    SmartMaterialSpinner spinbank;

    @BindView(R.id.subtileTop)
    TextView subtileTop;

    @BindView(R.id.txtChooseFile)
    TextView txtChooseFile;
    int type;
    private View.OnClickListener viewBuktiClick = new View.OnClickListener() { // from class: id.co.kredibel.view.reports.-$$Lambda$PostReportActivity$49r6CUWrecMdrD1S-34IMKbhjg4
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f$0.lambda$new$0$PostReportActivity(view);
        }
    };

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
    }

    @Override // id.co.kredibel.view.reports.ReportView
    public void onGetForm(ReportForm reportForm) {
    }

    public /* synthetic */ void lambda$new$0$PostReportActivity(View view) {
        takeGallery(this);
    }

    @Override // id.co.kredibel.view.base.BaseActionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_post_report);
        ButterKnife.bind(this);
        this.mCompressor = new FileCompressor(this);
        this.type = getIntent().getIntExtra("type", 0);
        this.nomor = getIntent().getStringExtra(Prop.NOMOR);
        this.nama = getIntent().getStringExtra(Prop.NAMA);
        this.bankName = getIntent().getStringExtra("bankName");
        StringBuilder sb = new StringBuilder();
        sb.append(getString(R.string.laporkan));
        sb.append(" ");
        sb.append(getString(this.type == Prop.BANK ? R.string.rek : R.string.phone));
        initToolbar(sb.toString(), new View.OnClickListener() { // from class: id.co.kredibel.view.reports.-$$Lambda$PostReportActivity$oWexDjNjdFNMfpopylC2boPEdcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$1$PostReportActivity(view);
            }
        });
        initViews();
        initAction();
        this.reportPresenter = new ReportPresenter(this);
    }

    public /* synthetic */ void lambda$onCreate$1$PostReportActivity(View view) {
        finish();
    }

    private void initViews() {
        if (this.type == Prop.BANK) {
            this.subtileTop.setText(R.string.label_rek_nama);
            this.layoutNorek.setHint(getString(R.string.label_no_rek));
            this.layoutNama.setHint(getString(R.string.label_rek_nama));
            this.spinbank.setVisibility(0);
        } else {
            this.subtileTop.setText(R.string.label_phone_terduga_penipu);
            this.layoutNorek.setHint(getString(R.string.label_phone));
            this.layoutNama.setHint(getString(R.string.label_phone_nama));
            this.spinbank.setVisibility(8);
            this.lblSubtileKontak.setVisibility(8);
        }
        this.edtNorek.setText(this.nomor);
        this.edtNorek.setEnabled(this.nomor == null);
        this.edtNama.setText(this.nama);
        this.edtNama.setEnabled(this.nama == null);
    }

    private void initAction() {
        if (this.type == Prop.BANK) {
            JSONArray jSONArrayOptJSONArray = ((JSONObject) Objects.requireNonNull(Utils.getJsonAssets(this, "bank.json"))).optJSONArray("data");
            this.bankList = new ArrayList();
            this.bankCodes = new ArrayList();
            for (int i = 0; i < ((JSONArray) Objects.requireNonNull(jSONArrayOptJSONArray)).length(); i++) {
                try {
                    this.bankCodes.add(jSONArrayOptJSONArray.getJSONObject(i).getString("code"));
                    this.bankList.add(jSONArrayOptJSONArray.getJSONObject(i).getString(AppMeasurementSdk.ConditionalUserProperty.NAME));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            this.spinbank.setAdapter((SpinnerAdapter) createAdapter(this.bankList));
            this.spinbank.setSelection(this.bankList.indexOf(this.bankName));
            this.spinbank.setEnabled(this.bankName == null);
            this.containerKontak.addView(new ViewItemContact(this, new OnAddRemoveContact() { // from class: id.co.kredibel.view.reports.-$$Lambda$PostReportActivity$zBksqujCRkMHoGsaYIyCtBLqKLw
                @Override // id.co.kredibel.view.reports.OnAddRemoveContact
                public final void OnAddOrRemove() {
                    this.f$0.lambda$initAction$2$PostReportActivity();
                }
            }));
            this.btnAddContact.setVisibility(0);
            this.btnAddContact.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.reports.-$$Lambda$PostReportActivity$y_bjV7L4PFINdUI6J77ixdbgEyk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$initAction$4$PostReportActivity(view);
                }
            });
        }
        this.imgAddImage.setOnClickListener(this.viewBuktiClick);
        this.txtChooseFile.setOnClickListener(this.viewBuktiClick);
        this.spinIdentitas.setAdapter((SpinnerAdapter) createAdapter(R.array.identitas));
        this.spinPlatform.setAdapter((SpinnerAdapter) createAdapter(R.array.platform));
        this.spinProduk.setAdapter((SpinnerAdapter) createAdapter(R.array.produk));
        this.btnSendReport.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.reports.-$$Lambda$PostReportActivity$a714mbZst3T7uD2Gdd97SBSkOWo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initAction$5$PostReportActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initAction$4$PostReportActivity(View view) {
        this.containerKontak.addView(new ViewItemContact(this, new OnAddRemoveContact() { // from class: id.co.kredibel.view.reports.-$$Lambda$PostReportActivity$aT2jCGiytDgFme8w5diA1Y9zLOQ
            @Override // id.co.kredibel.view.reports.OnAddRemoveContact
            public final void OnAddOrRemove() {
                this.f$0.lambda$null$3$PostReportActivity();
            }
        }));
        lambda$null$3$PostReportActivity();
    }

    public /* synthetic */ void lambda$initAction$5$PostReportActivity(View view) {
        if (isInputValid()) {
            ReportBody reportBody = new ReportBody();
            reportBody.setToken(Session.getUser().getToken());
            reportBody.setReporterName(((Editable) Objects.requireNonNull(this.edtNamaPelapor.getText())).toString());
            reportBody.setReporterIdType(this.spinIdentitas.getSelectedItem().toString());
            reportBody.setReporterIdCard(((Editable) Objects.requireNonNull(this.edtNoIdentitas.getText())).toString());
            reportBody.setReporterPhone(Session.getUser().getPhone());
            if (this.type == Prop.BANK) {
                reportBody.setBankName(this.bankCodes.get(this.bankList.indexOf(this.spinbank.getSelectedItem().toString())));
                reportBody.setBankHolder(this.bankCodes.get(this.bankList.indexOf(this.spinbank.getSelectedItem().toString().trim())));
                reportBody.setBankAccount(this.edtNorek.getText().toString());
            }
            reportBody.setChronology(this.edtKronologi.getText().toString());
            reportBody.setLoss(this.edtLoss.getText().toString());
            reportBody.setPlatform(this.spinPlatform.getSelectedItemPosition() + 1);
            reportBody.setProduct(this.spinProduk.getSelectedItemPosition() + 1);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < this.containerKontak.getChildCount(); i++) {
                if (this.containerKontak.getChildAt(i) instanceof ViewItemContact) {
                    arrayList.add(Integer.valueOf(((ViewItemContact) this.containerKontak.getChildAt(i)).getType()));
                    arrayList2.add(((ViewItemContact) this.containerKontak.getChildAt(i)).getEdtKontak().getText().toString());
                }
            }
            reportBody.setType(arrayList);
            reportBody.setContact(arrayList2);
            ArrayList arrayList3 = new ArrayList();
            for (int i2 = 0; i2 < this.containerBukti.getChildCount(); i2++) {
                if (this.containerBukti.getChildAt(i2) instanceof ViewThumbAttachment) {
                    arrayList3.add(((ViewThumbAttachment) this.containerBukti.getChildAt(i2)).getImageResponse().getData().getFilename());
                }
            }
            reportBody.setAttachment(arrayList3);
            if (this.type == Prop.BANK) {
                this.reportPresenter.postReportBank(Session.getUser().getToken(), reportBody);
            } else {
                this.reportPresenter.postReportPhone(Session.getUser().getToken(), reportBody);
            }
        }
    }

    boolean isInputValid() {
        boolean z = true;
        for (int i = 0; i < this.postContainer.getChildCount(); i++) {
            if (this.type == Prop.BANK && this.containerKontak.getChildCount() < 1) {
                Utils.showBallon(this, this.postContainer.getChildAt(i), getString(R.string.label_kontak_penjual));
                z = false;
            }
            if (this.postContainer.getChildAt(i) instanceof TextInputLayout) {
                if (this.postContainer.getChildAt(i).getVisibility() == 0 && ((TextInputLayout) this.postContainer.getChildAt(i)).getEditText().getText().toString().isEmpty()) {
                    Utils.showBallon(this, this.postContainer.getChildAt(i), ((TextInputLayout) this.postContainer.getChildAt(i)).getHint().toString());
                    z = false;
                    break;
                }
            } else {
                if ((this.postContainer.getChildAt(i) instanceof SmartMaterialSpinner) && this.postContainer.getChildAt(i).getVisibility() == 0 && ((SmartMaterialSpinner) this.postContainer.getChildAt(i)).getSelectedItemPosition() < 0) {
                    Utils.showBallon(this, this.postContainer.getChildAt(i), ((SmartMaterialSpinner) this.postContainer.getChildAt(i)).getHint().toString());
                    z = false;
                    break;
                }
            }
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.containerBukti.getChildCount(); i3++) {
            if (this.containerBukti.getChildAt(i3) instanceof ViewThumbAttachment) {
                i2++;
            }
        }
        if (i2 >= 1) {
            return z;
        }
        Utils.showBallon(this, this.containerBukti, getString(R.string.label_upload_bukti));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: validateContact, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$null$3$PostReportActivity() {
        if (this.containerKontak.getChildCount() > 1) {
            for (int i = 0; i < this.containerKontak.getChildCount(); i++) {
                if (this.containerKontak.getChildAt(i) instanceof ViewItemContact) {
                    ((ViewItemContact) this.containerKontak.getChildAt(i)).getBtnRemove().setVisibility(0);
                }
            }
            return;
        }
        ((ViewItemContact) this.containerKontak.getChildAt(0)).getBtnRemove().setVisibility(8);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == PERMISSION_REQ_INTERNAL_STORAGE) {
            takeGallery(this);
        } else if (i == PERMISSION_REQ_CAMERA) {
            takeCamera();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == PICK_GALLERY) {
                try {
                    attachBukti(this.mCompressor.compressToFile(new File(getRealPathFromUri(((Intent) Objects.requireNonNull(intent)).getData()))));
                    return;
                } catch (IOException e) {
                    Utils.log("CEK-DISINI:" + e.getMessage());
                    e.printStackTrace();
                    return;
                }
            }
            if (i == PICK_CAMERA) {
                try {
                    attachBukti(this.mCompressor.compressToFile(this.camerafile));
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: invalidateThumb, reason: merged with bridge method [inline-methods] */
    public void lambda$attachBukti$6$PostReportActivity() {
        if (this.containerBukti.getChildCount() == 2) {
            this.txtChooseFile.setVisibility(0);
            this.imgAddImage.setVisibility(8);
        } else {
            this.txtChooseFile.setVisibility(8);
            this.imgAddImage.setVisibility(0);
        }
    }

    private void attachBukti(File file) {
        this.containerBukti.addView(new ViewThumbAttachment(file, this, new ViewThumbAttachment.OnRemoveAction() { // from class: id.co.kredibel.view.reports.-$$Lambda$PostReportActivity$f1p5dXx4HUKOWz__ZMU25mNJeF0
            @Override // id.co.kredibel.view.attachment.ViewThumbAttachment.OnRemoveAction
            public final void onRemoved() {
                this.f$0.lambda$attachBukti$6$PostReportActivity();
            }
        }), this.containerBukti.getChildCount() == 2 ? 0 : this.containerBukti.getChildCount() - 2);
        lambda$attachBukti$6$PostReportActivity();
    }

    @Override // id.co.kredibel.view.reports.ReportView
    public void onReportSent(String str) {
        Intent intent = getIntent();
        intent.putExtra("message", str);
        setResult(-1, intent);
        finish();
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onProgress(boolean z) {
        this.progressBar.setVisibility(z ? 0 : 8);
        this.btnSendReport.setEnabled(!z);
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onError(String str) {
        showMessage(str);
    }
}
