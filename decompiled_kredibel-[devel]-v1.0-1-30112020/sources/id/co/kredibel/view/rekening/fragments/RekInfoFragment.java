package id.co.kredibel.view.rekening.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import butterknife.ButterKnife;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.response.Review;
import id.co.kredibel.model.data.remote.response.bank.AccountInformation;
import id.co.kredibel.view.custom.ViewItemReview;

/* loaded from: classes2.dex */
public class RekInfoFragment extends Fragment {
    private static RekInfoFragment rekInfoFragment;
    private AccountInformation accountInformation;

    @BindView(R.id.relLoadmore)
    RelativeLayout relLoadmore;
    private Review review;

    @BindView(R.id.reviewContainer)
    LinearLayout reviewContainer;

    @BindView(R.id.txtRating)
    TextView txtRating;

    @BindView(R.id.txtReport)
    TextView txtReport;

    @BindView(R.id.txtScore)
    TextView txtScore;

    public static RekInfoFragment newInstance() {
        if (rekInfoFragment == null) {
            rekInfoFragment = new RekInfoFragment();
        }
        return rekInfoFragment;
    }

    public static RekInfoFragment newInstance(AccountInformation accountInformation, Review review) {
        if (rekInfoFragment == null) {
            rekInfoFragment = new RekInfoFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("accountInformation", accountInformation);
        bundle.putParcelable("review", review);
        rekInfoFragment.setArguments(bundle);
        return rekInfoFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.accountInformation = (AccountInformation) getArguments().getParcelable("accountInformation");
            this.review = (Review) getArguments().getParcelable("review");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws NoSuchMethodException, SecurityException {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_rek_info, viewGroup, false);
        ButterKnife.bind(this, viewInflate);
        renderView();
        return viewInflate;
    }

    void renderView() {
        this.txtScore.setText(String.valueOf(this.accountInformation.getScore()));
        this.txtRating.setText(getString(this.accountInformation.getVerified().booleanValue() ? R.string.verified : R.string.not_verified));
        this.txtReport.setText(String.valueOf(this.review.getCountAll()));
        if (this.review.getReviews().size() > 0) {
            for (int i = 0; i < this.review.getReviews().size(); i++) {
                this.reviewContainer.addView(new ViewItemReview(getContext(), this.review.getReviews().get(i)));
            }
        }
        this.relLoadmore.setVisibility(this.review.getPagination().getCurrentPage().intValue() >= this.review.getPagination().getSkip().intValue() ? 8 : 0);
    }
}
