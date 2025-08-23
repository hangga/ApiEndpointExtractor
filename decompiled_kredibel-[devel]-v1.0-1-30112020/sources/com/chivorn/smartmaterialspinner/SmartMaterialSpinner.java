package com.chivorn.smartmaterialspinner;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentManager;
import com.chivorn.smartmaterialspinner.SearchableSpinnerDialog;
import com.chivorn.smartmaterialspinner.util.SoftKeyboardUtil;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class SmartMaterialSpinner<T> extends AppCompatSpinner implements AdapterView.OnItemSelectedListener, ValueAnimator.AnimatorUpdateListener, SearchableSpinnerDialog.OnSearchDialogEventListener, Serializable {
    public static final int DEFAULT_ARROW_WIDTH_DP = 10;
    private static final String TAG = SmartMaterialSpinner.class.getSimpleName();
    private boolean alignLabel;
    private boolean alwaysShowFloatingLabel;
    private int arrowColor;
    private int arrowPaddingBottom;
    private int arrowPaddingLeft;
    private int arrowPaddingRight;
    private int arrowPaddingTop;
    private float arrowSize;
    private int baseAlpha;
    private int baseColor;
    private float currentNbErrorLines;
    private int disabledColor;
    private int dismissSearchColor;
    private String dismissSearchText;
    private Integer dropdownView;
    private boolean enableDismissSearch;
    private boolean enableErrorLabel;
    private boolean enableFloatingLabel;
    private ObjectAnimator errorLabelAnimator;
    private int errorLabelPosX;
    private CharSequence errorText;
    private TextAlignment errorTextAlignment;
    private int errorTextColor;
    float errorTextHeight;
    private int errorTextPaddingBottom;
    private int errorTextPaddingTop;
    private int errorTextPaddingTopBottom;
    private TextPaint errorTextPaint;
    private Rect errorTextRect;
    private float errorTextSize;
    float errorTextWidth;
    private int extraPaddingBottom;
    private int extraPaddingTop;
    private TextPaint floatLabelTextPaint;
    private ObjectAnimator floatingLabelAnimator;
    private int floatingLabelBottomSpacing;
    private int floatingLabelColor;
    private int floatingLabelInsideSpacing;
    private float floatingLabelPercent;
    private float floatingLabelSize;
    private CharSequence floatingLabelText;
    private int floatingLabelTopSpacing;
    private int highlightColor;
    private CharSequence hint;
    private HintAdapter hintAdapter;
    private int hintColor;
    private float hintSize;
    private int innerPaddingBottom;
    private int innerPaddingLeft;
    private int innerPaddingRight;
    private int innerPaddingTop;
    private boolean isEnableDefaultSelect;
    private boolean isEnableSearchHeader;
    private boolean isErrorScrollPaddingInvoked;
    private boolean isFloatingLabelVisible;
    private boolean isMultilineError;
    private boolean isOnItemSelectedListenerOverride;
    private boolean isReSelectable;
    private boolean isRtl;
    private boolean isSearchable;
    private boolean isSelected;
    private boolean isShowItemListHint;
    private boolean isShowing;
    private List<T> item;
    private int itemColor;
    private int itemListBackground;
    private int itemListColor;
    private int itemListHintBackground;
    private int itemListHintColor;
    private float itemSize;
    private float itemTextHeight;
    private TextPaint itemTextPaint;
    private Rect itemTextRect;
    private float itemTextWidth;
    private Integer itemView;
    private int lastPosition;
    private int minContentHeight;
    private int minNbErrorLine;
    private OnEmptySpinnerClickListener onEmptySpinnerClickListener;
    private AdapterView.OnItemSelectedListener onItemSelectedListener;
    private Paint paint;
    private int rightLeftSpinnerPadding;
    private int searchBackgroundColor;
    private Drawable searchBackgroundDrawable;
    private List<Object> searchDialogItem;
    private String searchHeaderText;
    private int searchHeaderTextColor;
    private String searchHint;
    private int searchHintColor;
    private int searchTextColor;
    private SearchableSpinnerDialog searchableSpinnerDialog;
    private int selectedItemListColor;
    private Path selectorPath;
    private Point[] selectorPoints;
    private OnSpinnerEventListener spinnerEventsListener;
    private StaticLayout staticLayout;
    private TextView tvSpinnerItem;
    private Typeface typeface;
    private int underlineColor;
    private float underlineSize;
    private int underlineTopSpacing;

    public interface OnEmptySpinnerClickListener {
        void onEmptySpinnerClicked();
    }

    public interface OnSpinnerEventListener {
        void onSpinnerClosed(SmartMaterialSpinner smartMaterialSpinner);

        void onSpinnerOpened(SmartMaterialSpinner smartMaterialSpinner);
    }

    public enum TextAlignment {
        ALIGN_LEFT,
        ALIGN_CENTER,
        ALIGN_RIGHT
    }

    public SmartMaterialSpinner(Context context) throws Resources.NotFoundException {
        super(context);
        this.isSearchable = false;
        this.isEnableSearchHeader = true;
        this.enableDismissSearch = false;
        this.lastPosition = -1;
        this.errorTextAlignment = TextAlignment.ALIGN_LEFT;
        this.isShowItemListHint = true;
        this.isEnableDefaultSelect = true;
        this.isShowing = false;
        this.isErrorScrollPaddingInvoked = false;
        this.isReSelectable = false;
        init(context, null);
    }

    public SmartMaterialSpinner(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.isSearchable = false;
        this.isEnableSearchHeader = true;
        this.enableDismissSearch = false;
        this.lastPosition = -1;
        this.errorTextAlignment = TextAlignment.ALIGN_LEFT;
        this.isShowItemListHint = true;
        this.isEnableDefaultSelect = true;
        this.isShowing = false;
        this.isErrorScrollPaddingInvoked = false;
        this.isReSelectable = false;
        init(context, attributeSet);
    }

    public SmartMaterialSpinner(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.isSearchable = false;
        this.isEnableSearchHeader = true;
        this.enableDismissSearch = false;
        this.lastPosition = -1;
        this.errorTextAlignment = TextAlignment.ALIGN_LEFT;
        this.isShowItemListHint = true;
        this.isEnableDefaultSelect = true;
        this.isShowing = false;
        this.isErrorScrollPaddingInvoked = false;
        this.isReSelectable = false;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        setOnItemSelectedListener(this);
        removeDefaultSelector(getBackground());
        initSearchableDialogObject();
        initAttributes(context, attributeSet);
        initDimensions(context, attributeSet);
        initPaintObjects();
        initPadding();
        initFloatingLabelAnimator();
        configSearchableDialog();
        float paddingTop = getPaddingTop() + getPaddingBottom() + this.minContentHeight;
        float f = this.itemSize;
        float f2 = this.hintSize;
        if (f <= f2) {
            f = f2;
        }
        setMinimumHeight((int) (paddingTop + f));
        setItem(new ArrayList());
    }

    private void initAttributes(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.colorControlNormal, R.attr.colorAccent});
        int color = ContextCompat.getColor(context, R.color.smsp_base_color);
        int color2 = ContextCompat.getColor(context, R.color.smsp_base_color);
        int color3 = ContextCompat.getColor(context, R.color.smsp_error_color);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R.styleable.SmartMaterialSpinner);
        String string = typedArrayObtainStyledAttributes2.getString(R.styleable.SmartMaterialSpinner_smsp_typeface);
        if (string != null) {
            if (!string.contains(".")) {
                string = string + ".ttf";
            }
            try {
                this.typeface = ResourcesCompat.getFont(getContext(), getResources().getIdentifier(string.substring(string.lastIndexOf("/") + 1, string.lastIndexOf(".")), "font", getContext().getPackageName()));
            } catch (Throwable unused) {
            }
            if (this.typeface == null) {
                this.typeface = Typeface.createFromAsset(getContext().getAssets(), string);
            }
        }
        this.baseColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_baseColor, color);
        this.highlightColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_highlightColor, color2);
        this.errorTextSize = typedArrayObtainStyledAttributes2.getDimension(R.styleable.SmartMaterialSpinner_smsp_errorTextSize, getResources().getDimensionPixelSize(R.dimen.smsp_default_error_text_size));
        this.errorTextColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_errorTextColor, color3);
        this.disabledColor = ContextCompat.getColor(context, R.color.smsp_disabled_color);
        this.underlineColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_underlineColor, ContextCompat.getColor(context, R.color.smsp_underline_color));
        this.errorText = typedArrayObtainStyledAttributes2.getString(R.styleable.SmartMaterialSpinner_smsp_errorText);
        this.errorTextAlignment = getErrorTextAlignment(typedArrayObtainStyledAttributes2.getInt(R.styleable.SmartMaterialSpinner_smsp_errorTextAlignment, 0));
        this.hint = typedArrayObtainStyledAttributes2.getString(R.styleable.SmartMaterialSpinner_smsp_hint) == null ? "" : typedArrayObtainStyledAttributes2.getString(R.styleable.SmartMaterialSpinner_smsp_hint);
        this.floatingLabelText = typedArrayObtainStyledAttributes2.getString(R.styleable.SmartMaterialSpinner_smsp_floatingLabelText);
        this.hintColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_hintColor, ContextCompat.getColor(context, R.color.smsp_hint_color));
        this.itemListHintColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_itemListHintColor, ContextCompat.getColor(context, R.color.smsp_item_list_hint_color));
        this.itemListHintBackground = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_itemListHintBackgroundColor, ContextCompat.getColor(context, R.color.smsp_item_list_hint_background));
        this.itemListBackground = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_itemListBackgroundColor, ContextCompat.getColor(context, R.color.smsp_item_list_background));
        this.itemSize = typedArrayObtainStyledAttributes2.getDimension(R.styleable.SmartMaterialSpinner_smsp_itemSize, getResources().getDimension(R.dimen.smsp_default_text_and_hint_size));
        this.itemColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_itemColor, ViewCompat.MEASURED_STATE_MASK);
        this.itemListColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_itemListColor, ViewCompat.MEASURED_STATE_MASK);
        this.selectedItemListColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_selectedItemListColor, ContextCompat.getColor(context, R.color.smsp_selected_color));
        this.hintSize = typedArrayObtainStyledAttributes2.getDimension(R.styleable.SmartMaterialSpinner_smsp_hintSize, getResources().getDimension(R.dimen.smsp_default_hint_size));
        this.floatingLabelSize = typedArrayObtainStyledAttributes2.getDimension(R.styleable.SmartMaterialSpinner_smsp_floatingLabelSize, getResources().getDimension(R.dimen.smsp_default_floating_label_size));
        this.floatingLabelColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_floatingLabelColor, ContextCompat.getColor(context, R.color.smsp_floating_label_color));
        this.isMultilineError = typedArrayObtainStyledAttributes2.getBoolean(R.styleable.SmartMaterialSpinner_smsp_multilineError, true);
        this.minNbErrorLine = typedArrayObtainStyledAttributes2.getInt(R.styleable.SmartMaterialSpinner_smsp_nbErrorLine, 1);
        this.currentNbErrorLines = this.minNbErrorLine;
        this.alignLabel = typedArrayObtainStyledAttributes2.getBoolean(R.styleable.SmartMaterialSpinner_smsp_alignLabel, true);
        this.underlineSize = typedArrayObtainStyledAttributes2.getDimension(R.styleable.SmartMaterialSpinner_smsp_underlineSize, 0.6f);
        this.arrowColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_arrowColor, this.baseColor);
        this.arrowSize = typedArrayObtainStyledAttributes2.getDimension(R.styleable.SmartMaterialSpinner_smsp_arrowSize, dpToPx(10.0f));
        this.enableErrorLabel = typedArrayObtainStyledAttributes2.getBoolean(R.styleable.SmartMaterialSpinner_smsp_enableErrorLabel, true);
        this.enableFloatingLabel = typedArrayObtainStyledAttributes2.getBoolean(R.styleable.SmartMaterialSpinner_smsp_enableFloatingLabel, true);
        this.alwaysShowFloatingLabel = typedArrayObtainStyledAttributes2.getBoolean(R.styleable.SmartMaterialSpinner_smsp_alwaysShowFloatingLabel, false);
        this.isRtl = typedArrayObtainStyledAttributes2.getBoolean(R.styleable.SmartMaterialSpinner_smsp_isRtl, false);
        this.itemView = Integer.valueOf(typedArrayObtainStyledAttributes2.getResourceId(R.styleable.SmartMaterialSpinner_smsp_itemView, R.layout.smart_material_spinner_item_layout));
        this.dropdownView = Integer.valueOf(typedArrayObtainStyledAttributes2.getResourceId(R.styleable.SmartMaterialSpinner_smsp_dropdownView, R.layout.smart_material_spinner_dropdown_item_layout));
        this.isSearchable = typedArrayObtainStyledAttributes2.getBoolean(R.styleable.SmartMaterialSpinner_smsp_isSearchable, false);
        this.isEnableSearchHeader = typedArrayObtainStyledAttributes2.getBoolean(R.styleable.SmartMaterialSpinner_smsp_enableSearchHeader, true);
        this.searchHeaderText = typedArrayObtainStyledAttributes2.getString(R.styleable.SmartMaterialSpinner_smsp_searchHeaderText);
        this.searchHeaderTextColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_searchHeaderTextColor, ContextCompat.getColor(context, R.color.smsp_search_header_text_color));
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(R.styleable.SmartMaterialSpinner_smsp_searchHeaderBackgroundColor, 0);
        if (Build.VERSION.SDK_INT >= 16 && resourceId != 0) {
            setSearchHeaderBackgroundColor(AppCompatResources.getDrawable(getContext(), resourceId));
        } else {
            setSearchHeaderBackgroundColor(typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_searchHeaderBackgroundColor, ContextCompat.getColor(context, R.color.smsp_search_header_background)));
        }
        this.searchHint = typedArrayObtainStyledAttributes2.getString(R.styleable.SmartMaterialSpinner_smsp_searchHint);
        this.searchHintColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_searchHintColor, 0);
        this.searchTextColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_searchTextColor, 0);
        int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(R.styleable.SmartMaterialSpinner_smsp_searchBackgroundColor, 0);
        if (Build.VERSION.SDK_INT >= 16 && resourceId2 != 0) {
            setSearchBackgroundColor(AppCompatResources.getDrawable(getContext(), resourceId2));
        } else {
            setSearchBackgroundColor(typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_searchBackgroundColor, ContextCompat.getColor(context, R.color.smsp_search_background)));
        }
        this.isReSelectable = typedArrayObtainStyledAttributes2.getBoolean(R.styleable.SmartMaterialSpinner_smsp_isReSelectable, false);
        this.enableDismissSearch = typedArrayObtainStyledAttributes2.getBoolean(R.styleable.SmartMaterialSpinner_smsp_enableDismissSearch, false);
        this.dismissSearchText = typedArrayObtainStyledAttributes2.getString(R.styleable.SmartMaterialSpinner_smsp_dismissSearchText);
        this.dismissSearchColor = typedArrayObtainStyledAttributes2.getColor(R.styleable.SmartMaterialSpinner_smsp_dismissSearchColor, ContextCompat.getColor(context, R.color.smsp_dismiss_color));
        typedArrayObtainStyledAttributes2.recycle();
        this.lastPosition = -1;
    }

    private void initSearchableDialogObject() {
        this.searchDialogItem = new ArrayList();
        this.searchableSpinnerDialog = SearchableSpinnerDialog.newInstance(this, this.searchDialogItem);
    }

    private void configSearchableDialog() {
        setSearchable(this.isSearchable);
        setEnableSearchHeader(this.isEnableSearchHeader);
        setSearchHeaderText(this.searchHeaderText);
        setSearchHeaderTextColor(this.searchHeaderTextColor);
        setSearchHint(this.searchHint);
        setSearchListItemColor(this.itemListColor);
        setSelectedSearchItemColor(this.selectedItemListColor);
        setSearchHintColor(this.searchHintColor);
        setSearchTextColor(this.searchTextColor);
        setSearchTypeFace(this.typeface);
        setSearchListItemBackgroundColor(this.itemListBackground);
        int i = this.searchBackgroundColor;
        if (i != 0) {
            setSearchBackgroundColor(i);
        } else if (this.searchBackgroundDrawable != null && Build.VERSION.SDK_INT >= 16) {
            setSearchBackgroundColor(this.searchBackgroundDrawable);
        }
        enableDismissSearch(this.enableDismissSearch);
        configDismissSearchText(this.dismissSearchText);
        configDismissSearchColor(this.dismissSearchColor);
    }

    private void removeDefaultSelector(Drawable drawable) {
        if ((drawable instanceof LayerDrawable) || (drawable instanceof NinePatchDrawable) || ((drawable instanceof StateListDrawable) && (drawable.getCurrent() instanceof NinePatchDrawable))) {
            setBackgroundResource(R.drawable.smsp_transparent_color);
        }
    }

    private void configDropdownWidthAfterDataReady() {
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.chivorn.smartmaterialspinner.SmartMaterialSpinner.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (Build.VERSION.SDK_INT >= 16) {
                    SmartMaterialSpinner.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
                if (SmartMaterialSpinner.this.getWidth() != 0 && SmartMaterialSpinner.this.getHeight() != 0) {
                    SmartMaterialSpinner smartMaterialSpinner = SmartMaterialSpinner.this;
                    smartMaterialSpinner.setDropDownWidth(smartMaterialSpinner.getWidth());
                    if (SmartMaterialSpinner.this.getDropDownVerticalOffset() <= 0) {
                        SmartMaterialSpinner smartMaterialSpinner2 = SmartMaterialSpinner.this;
                        int iDpToPx = smartMaterialSpinner2.dpToPx(smartMaterialSpinner2.underlineSize);
                        SmartMaterialSpinner.this.setDropDownVerticalOffset((SmartMaterialSpinner.this.getHeight() - SmartMaterialSpinner.this.getPaddingBottom()) + SmartMaterialSpinner.this.underlineTopSpacing + iDpToPx);
                    }
                }
                if (SmartMaterialSpinner.this.isSpinnerEmpty()) {
                    SmartMaterialSpinner.this.setDropDownWidth(0);
                    SmartMaterialSpinner.this.setDropDownVerticalOffset(0);
                }
                SmartMaterialSpinner smartMaterialSpinner3 = SmartMaterialSpinner.this;
                smartMaterialSpinner3.setErrorText(smartMaterialSpinner3.errorText);
            }
        });
    }

    private void initPaintObjects() throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.smsp_default_error_text_size);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.smsp_default_floating_label_size);
        this.paint = new Paint(1);
        this.errorTextPaint = new TextPaint(1);
        this.floatLabelTextPaint = new TextPaint(1);
        this.itemTextPaint = new TextPaint(1);
        this.errorTextRect = new Rect();
        this.itemTextRect = new Rect();
        this.errorTextPaint.setTextSize(dimensionPixelSize);
        this.floatLabelTextPaint.setTextSize(dimensionPixelSize2);
        Typeface typeface = this.typeface;
        if (typeface != null) {
            this.errorTextPaint.setTypeface(typeface);
            this.floatLabelTextPaint.setTypeface(this.typeface);
            this.itemTextPaint.setTypeface(this.typeface);
        }
        this.errorTextPaint.setColor(this.baseColor);
        this.baseAlpha = this.errorTextPaint.getAlpha();
        this.selectorPath = new Path();
        this.selectorPath.setFillType(Path.FillType.EVEN_ODD);
        this.selectorPoints = new Point[3];
        for (int i = 0; i < 3; i++) {
            this.selectorPoints[i] = new Point();
        }
    }

    private void initPadding() {
        this.innerPaddingTop = getPaddingTop();
        this.innerPaddingLeft = getPaddingLeft();
        this.innerPaddingRight = getPaddingRight();
        this.innerPaddingBottom = getPaddingBottom();
        this.extraPaddingTop = this.enableFloatingLabel ? this.floatingLabelTopSpacing + this.floatingLabelInsideSpacing + this.floatingLabelBottomSpacing : this.floatingLabelBottomSpacing;
        updateBottomPadding();
    }

    private void updateBottomPadding() {
        Paint.FontMetrics fontMetrics = this.errorTextPaint.getFontMetrics();
        if (this.errorText != null) {
            this.extraPaddingBottom = ((int) (this.errorTextPaddingTop + this.underlineTopSpacing + this.errorTextPaddingBottom + this.underlineSize)) + (this.errorTextPaddingTopBottom * 2);
        } else {
            this.extraPaddingBottom = this.underlineTopSpacing + this.errorTextPaddingBottom;
        }
        if (this.enableErrorLabel) {
            this.extraPaddingBottom += (int) ((fontMetrics.descent - fontMetrics.ascent) * this.currentNbErrorLines);
        }
        updatePadding();
        measureErrorText();
    }

    private void updatePadding() {
        int i = this.innerPaddingLeft;
        int i2 = this.innerPaddingTop + this.extraPaddingTop;
        int i3 = this.innerPaddingRight;
        int i4 = this.innerPaddingBottom + this.extraPaddingBottom;
        super.setPadding(i, i2, i3, i4);
        float f = i2 + i4 + this.minContentHeight;
        float f2 = this.itemSize;
        float f3 = this.hintSize;
        if (f2 <= f3) {
            f2 = f3;
        }
        setMinimumHeight((int) (f + f2));
    }

    private void initDimensions(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SmartMaterialSpinner);
        this.underlineTopSpacing = getResources().getDimensionPixelSize(R.dimen.smsp_underline_top_spacing);
        this.errorTextPaddingBottom = getResources().getDimensionPixelSize(R.dimen.smsp_error_text_padding_bottom);
        this.floatingLabelTopSpacing = getResources().getDimensionPixelSize(R.dimen.smsp_floating_label_top_spacing);
        this.floatingLabelBottomSpacing = getResources().getDimensionPixelSize(R.dimen.smsp_floating_label_bottom_spacing);
        this.rightLeftSpinnerPadding = this.alignLabel ? getResources().getDimensionPixelSize(R.dimen.smsp_right_left_spinner_padding) : 0;
        this.floatingLabelInsideSpacing = getResources().getDimensionPixelSize(R.dimen.smsp_floating_label_inside_spacing);
        this.errorTextPaddingTop = getResources().getDimensionPixelSize(R.dimen.smsp_error_text_padding_top);
        this.errorTextPaddingTopBottom = getResources().getDimensionPixelSize(R.dimen.smsp_error_text_padding_top_bottom);
        this.minContentHeight = getResources().getDimensionPixelSize(R.dimen.smsp_min_content_height);
        this.arrowPaddingLeft = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SmartMaterialSpinner_smsp_arrowPaddingLeft, 0);
        this.arrowPaddingTop = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SmartMaterialSpinner_smsp_arrowPaddingTop, 0);
        this.arrowPaddingRight = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SmartMaterialSpinner_smsp_arrowPaddingRight, getResources().getDimensionPixelSize(R.dimen.smsp_default_arrow_padding_right));
        this.arrowPaddingBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SmartMaterialSpinner_smsp_arrowPaddingBottom, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void initFloatingLabelAnimator() {
        if (this.floatingLabelAnimator == null) {
            this.floatingLabelAnimator = ObjectAnimator.ofFloat(this, "floatingLabelPercent", 0.0f, 1.0f);
            this.floatingLabelAnimator.addUpdateListener(this);
        }
    }

    public void showFloatingLabel() {
        ObjectAnimator objectAnimator = this.floatingLabelAnimator;
        if (objectAnimator != null) {
            this.isFloatingLabelVisible = true;
            if (objectAnimator.isRunning()) {
                this.floatingLabelAnimator.reverse();
            } else {
                this.floatingLabelAnimator.start();
            }
        }
    }

    public void hideFloatingLabel() {
        ObjectAnimator objectAnimator = this.floatingLabelAnimator;
        if (objectAnimator != null) {
            this.isFloatingLabelVisible = false;
            objectAnimator.reverse();
        }
    }

    private void startErrorScrollingAnimator() {
        int iRound = Math.round(this.errorTextPaint.measureText(this.errorText.toString()));
        ObjectAnimator objectAnimator = this.errorLabelAnimator;
        if (objectAnimator == null || (objectAnimator.getPropertyName() != null && !this.errorLabelAnimator.getPropertyName().equals("errorLabelPosX"))) {
            this.errorLabelAnimator = ObjectAnimator.ofInt(this, "errorLabelPosX", 0, iRound + (getWidth() / 2));
            this.errorLabelAnimator.setStartDelay(1000L);
            this.errorLabelAnimator.setInterpolator(new LinearInterpolator());
            this.errorLabelAnimator.setDuration((long) ((this.errorText.length() * 230) + (this.errorTextSize * 100.0f)));
            this.errorLabelAnimator.addUpdateListener(this);
            this.errorLabelAnimator.setRepeatCount(-1);
        } else {
            this.errorLabelAnimator.setIntValues(0, iRound + (getWidth() / 2));
        }
        this.errorLabelAnimator.start();
    }

    private void startErrorMultilineAnimator(float f) {
        ObjectAnimator objectAnimator = this.errorLabelAnimator;
        if (objectAnimator == null || (objectAnimator.getPropertyName() != null && !this.errorLabelAnimator.getPropertyName().equals("currentNbErrorLines"))) {
            this.errorLabelAnimator = ObjectAnimator.ofFloat(this, "currentNbErrorLines", f);
        } else {
            this.errorLabelAnimator.setFloatValues(f);
        }
        this.errorLabelAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int dpToPx(float f) {
        return Math.round(TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics()));
    }

    private float pxToDp(float f) {
        return f * getContext().getResources().getDisplayMetrics().density;
    }

    private boolean needScrollingAnimation() {
        if (this.errorText != null) {
            return this.errorTextPaint.measureText(this.errorText.toString(), 0, this.errorText.length()) > ((float) (getWidth() - this.rightLeftSpinnerPadding));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void configStaticLayout(CharSequence charSequence, TextPaint textPaint, int i) {
        textPaint.setTextSize(this.errorTextSize);
        if (Build.VERSION.SDK_INT >= 23) {
            this.staticLayout = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setAlignment(getErrorTextLayoutAlignment(this.errorTextAlignment)).setLineSpacing(0.0f, 1.0f).setIncludePad(true).build();
        } else {
            this.staticLayout = new StaticLayout(this.errorText, textPaint, i, getErrorTextLayoutAlignment(this.errorTextAlignment), 1.0f, 0.0f, true);
        }
    }

    private int prepareBottomPadding() {
        final int[] iArr = {this.minNbErrorLine};
        if (this.errorText != null) {
            final int[] iArr2 = {(getWidth() - getPaddingRight()) - getPaddingLeft()};
            if (iArr2[0] <= 0) {
                getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.chivorn.smartmaterialspinner.SmartMaterialSpinner.2
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        if (Build.VERSION.SDK_INT >= 16) {
                            SmartMaterialSpinner.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        }
                        iArr2[0] = (SmartMaterialSpinner.this.getWidth() - SmartMaterialSpinner.this.getPaddingRight()) - SmartMaterialSpinner.this.getPaddingLeft();
                        SmartMaterialSpinner smartMaterialSpinner = SmartMaterialSpinner.this;
                        smartMaterialSpinner.configStaticLayout(smartMaterialSpinner.errorText, SmartMaterialSpinner.this.errorTextPaint, iArr2[0]);
                        iArr[0] = Math.max(SmartMaterialSpinner.this.minNbErrorLine, SmartMaterialSpinner.this.staticLayout.getLineCount());
                    }
                });
                this.currentNbErrorLines = iArr[0];
                return iArr[0];
            }
            configStaticLayout(this.errorText, this.errorTextPaint, iArr2[0]);
            iArr[0] = Math.max(this.minNbErrorLine, this.staticLayout.getLineCount());
        }
        this.currentNbErrorLines = iArr[0];
        return iArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSpinnerEmpty() {
        HintAdapter hintAdapter = this.hintAdapter;
        if (hintAdapter != null && hintAdapter.getCount() == 0 && this.hint == null) {
            return true;
        }
        HintAdapter hintAdapter2 = this.hintAdapter;
        if (hintAdapter2 != null && hintAdapter2.getCount() == 1 && getCount() == 0 && this.hint != null) {
            return true;
        }
        List<T> list = this.item;
        return list != null && list.size() == 0 && getCount() == 1 && this.hint != null;
    }

    private AppCompatActivity scanForActivity(Context context) {
        if (context instanceof AppCompatActivity) {
            return (AppCompatActivity) context;
        }
        if (context instanceof ContextWrapper) {
            return scanForActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int iDpToPx = dpToPx(this.underlineSize);
        int height = (getHeight() - getPaddingBottom()) + this.underlineTopSpacing;
        int paddingTop = (int) (getPaddingTop() - (this.floatingLabelPercent * this.floatingLabelBottomSpacing));
        if (this.errorText != null && this.enableErrorLabel) {
            this.paint.setColor(this.underlineColor);
            this.errorTextPaint.setColor(this.errorTextColor);
            this.errorTextPaint.setTextSize(this.errorTextSize);
            float f = this.errorTextPaddingTop + height + this.errorTextPaddingTopBottom + iDpToPx;
            if (this.isMultilineError) {
                if (this.staticLayout == null) {
                    prepareBottomPadding();
                }
                canvas.save();
                canvas.translate((this.rightLeftSpinnerPadding + 0) - this.errorLabelPosX, f - dpToPx(4.0f));
                this.staticLayout.draw(canvas);
                canvas.restore();
            } else {
                if (!this.isErrorScrollPaddingInvoked) {
                    this.isErrorScrollPaddingInvoked = true;
                    updateBottomPadding();
                }
                canvas.drawText(this.errorText.toString(), (this.rightLeftSpinnerPadding + 0) - this.errorLabelPosX, this.errorTextHeight + f, this.errorTextPaint);
                if (this.errorLabelPosX > 0) {
                    canvas.save();
                    canvas.translate(this.errorTextPaint.measureText(this.errorText.toString()) + (getWidth() / 2.0f), 0.0f);
                    canvas.drawText(this.errorText.toString(), (this.rightLeftSpinnerPadding + 0) - this.errorLabelPosX, f + this.errorTextHeight, this.errorTextPaint);
                    canvas.restore();
                }
            }
        } else if (this.isSelected || hasFocus()) {
            this.paint.setColor(this.underlineColor);
        } else {
            this.paint.setColor(isEnabled() ? this.underlineColor : this.disabledColor);
        }
        canvas.drawRect(0, height, width, height + iDpToPx, this.paint);
        if ((this.hint != null || this.floatingLabelText != null) && this.enableFloatingLabel) {
            if (this.isSelected || hasFocus()) {
                this.floatLabelTextPaint.setColor(this.floatingLabelColor);
            } else {
                this.floatLabelTextPaint.setColor(isEnabled() ? this.floatingLabelColor : this.disabledColor);
            }
            if (this.floatingLabelAnimator.isRunning() || !this.isFloatingLabelVisible) {
                TextPaint textPaint = this.floatLabelTextPaint;
                float f2 = this.floatingLabelPercent;
                double d = f2;
                Double.isNaN(d);
                double d2 = this.baseAlpha;
                Double.isNaN(d2);
                double d3 = ((d * 0.8d) + 0.2d) * d2;
                double d4 = f2;
                Double.isNaN(d4);
                textPaint.setAlpha((int) (d3 * d4));
            }
            this.floatLabelTextPaint.setTextSize(this.floatingLabelSize);
            CharSequence charSequence = this.floatingLabelText;
            if (charSequence == null) {
                charSequence = this.hint;
            }
            String string = charSequence.toString();
            if (this.isRtl) {
                canvas.drawText(string, (getWidth() - this.rightLeftSpinnerPadding) - this.floatLabelTextPaint.measureText(string), paddingTop, this.floatLabelTextPaint);
            } else {
                canvas.drawText(string, this.rightLeftSpinnerPadding + 0, paddingTop, this.floatLabelTextPaint);
            }
        }
        drawSelector(canvas, ((getWidth() - this.rightLeftSpinnerPadding) - this.arrowPaddingRight) + this.arrowPaddingLeft, (int) (((((getPaddingTop() - this.arrowPaddingBottom) + this.arrowPaddingTop) + (this.minContentHeight / 2.0f)) + (this.itemSize / 2.0f)) - this.floatingLabelTopSpacing));
    }

    private void drawSelector(Canvas canvas, int i, int i2) {
        this.paint.setColor(isEnabled() ? this.arrowColor : this.disabledColor);
        Point[] pointArr = this.selectorPoints;
        Point point = pointArr[0];
        Point point2 = pointArr[1];
        Point point3 = pointArr[2];
        int i3 = ((int) this.arrowSize) / 2;
        if (this.isShowing) {
            point.set(i - i3, i2);
            int i4 = i2 + i3;
            point2.set(i - (i3 * 2), i4);
            point3.set(i, i4);
        } else {
            point.set(i, i2);
            point2.set(i - (i3 * 2), i2);
            point3.set(i - i3, i2 + i3);
        }
        this.selectorPath.reset();
        this.selectorPath.moveTo(point.x, point.y);
        this.selectorPath.lineTo(point2.x, point2.y);
        this.selectorPath.lineTo(point3.x, point3.y);
        this.selectorPath.close();
        canvas.drawPath(this.selectorPath, this.paint);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        if (i == 0) {
            configDropdownWidthAfterDataReady();
        }
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            SoftKeyboardUtil.hideSoftKeyboard(getContext());
            AppCompatActivity appCompatActivityScanForActivity = scanForActivity(getContext());
            if (appCompatActivityScanForActivity != null) {
                appCompatActivityScanForActivity.getWindow().setSoftInputMode(3);
                View currentFocus = appCompatActivityScanForActivity.getCurrentFocus();
                if (currentFocus instanceof EditText) {
                    currentFocus.clearFocus();
                    SoftKeyboardUtil.hideSoftKeyboard(getContext());
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AppCompatSpinner, android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && motionEvent.getAction() == 1) {
            return performClick();
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatSpinner, android.widget.Spinner, android.view.View
    public boolean performClick() {
        if (isSpinnerClickable()) {
            this.isShowing = false;
            this.onEmptySpinnerClickListener.onEmptySpinnerClicked();
            return true;
        }
        if (this.isSearchable && this.hintAdapter != null) {
            this.searchDialogItem.clear();
            for (int i = this.hint != null ? 1 : 0; i < this.hintAdapter.getCount(); i++) {
                this.searchDialogItem.add(this.hintAdapter.getItem(i));
            }
            AppCompatActivity appCompatActivityScanForActivity = scanForActivity(getContext());
            if (appCompatActivityScanForActivity != null) {
                FragmentManager supportFragmentManager = appCompatActivityScanForActivity.getSupportFragmentManager();
                if (!isShowing()) {
                    this.isShowing = true;
                    this.searchableSpinnerDialog.show(supportFragmentManager, "TAG");
                }
                OnSpinnerEventListener onSpinnerEventListener = this.spinnerEventsListener;
                if (onSpinnerEventListener != null) {
                    onSpinnerEventListener.onSpinnerOpened(this);
                }
                invalidate();
                return true;
            }
        } else if (isSpinnerEmpty()) {
            this.isShowing = false;
            return true;
        }
        this.isShowing = true;
        OnSpinnerEventListener onSpinnerEventListener2 = this.spinnerEventsListener;
        if (onSpinnerEventListener2 != null) {
            onSpinnerEventListener2.onSpinnerOpened(this);
        }
        invalidate();
        return super.performClick();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (isShowing() && z) {
            dismiss();
        }
        super.onWindowFocusChanged(z);
    }

    public void setOnSpinnerEventListener(OnSpinnerEventListener onSpinnerEventListener) {
        this.spinnerEventsListener = onSpinnerEventListener;
    }

    public void dismiss() {
        this.isShowing = false;
        OnSpinnerEventListener onSpinnerEventListener = this.spinnerEventsListener;
        if (onSpinnerEventListener != null) {
            onSpinnerEventListener.onSpinnerClosed(this);
        }
        invalidate();
    }

    public boolean isShowing() {
        return this.isShowing;
    }

    @Override // android.widget.AdapterView
    public int getSelectedItemPosition() {
        int selectedItemPosition = super.getSelectedItemPosition();
        return this.hint != null ? selectedItemPosition - 1 : selectedItemPosition;
    }

    @Override // android.widget.AdapterView
    public long getSelectedItemId() {
        long selectedItemId = super.getSelectedItemId();
        return this.hint != null ? selectedItemId - 1 : selectedItemId;
    }

    @Override // android.widget.AdapterView
    public Object getItemAtPosition(int i) {
        if (this.hint != null) {
            i++;
        }
        HintAdapter hintAdapter = this.hintAdapter;
        if (hintAdapter == null || i < 0) {
            return null;
        }
        return hintAdapter.getItem(i);
    }

    @Override // android.widget.AdapterView
    public long getItemIdAtPosition(int i) {
        if (this.hint != null) {
            i++;
        }
        HintAdapter hintAdapter = this.hintAdapter;
        if (hintAdapter == null || i < 0) {
            return Long.MIN_VALUE;
        }
        return hintAdapter.getItemId(i);
    }

    @Override // android.widget.AbsSpinner, android.widget.AdapterView
    public void setSelection(final int i) {
        if (this.isShowing && !this.isSearchable && this.hint != null) {
            i--;
        }
        post(new Runnable() { // from class: com.chivorn.smartmaterialspinner.SmartMaterialSpinner.3
            @Override // java.lang.Runnable
            public void run() {
                SmartMaterialSpinner smartMaterialSpinner = SmartMaterialSpinner.this;
                SmartMaterialSpinner.super.setSelection(smartMaterialSpinner.hint != null ? i + 1 : i, false);
                SmartMaterialSpinner.this.searchableSpinnerDialog.setSelectedPosition(i);
                SmartMaterialSpinner.this.checkReSelectable(i);
            }
        });
    }

    @Override // android.widget.AbsSpinner
    public void setSelection(int i, boolean z) {
        if (this.isShowing && !this.isSearchable && this.hint != null) {
            i--;
        }
        super.setSelection(this.hint != null ? i + 1 : i, z);
        this.searchableSpinnerDialog.setSelectedPosition(i);
        checkReSelectable(i);
    }

    public void clearSelection() {
        setSelection(-1);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    private boolean clearOldSelectedPosition() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        try {
            Field declaredField = getClass().getSuperclass().getSuperclass().getSuperclass().getSuperclass().getDeclaredField("mOldSelectedPosition");
            declaredField.setAccessible(true);
            declaredField.setInt(this, -1);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkReSelectable(int i) {
        AdapterView.OnItemSelectedListener onItemSelectedListener;
        if (i == this.lastPosition && i == getSelectedItemPosition() && this.lastPosition != -1 && this.isReSelectable && (onItemSelectedListener = this.onItemSelectedListener) != null) {
            onItemSelectedListener.onItemSelected(this, getSelectedView(), i, getSelectedItemId());
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        invalidate();
    }

    @Override // android.widget.AdapterView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        if (this.onItemSelectedListener == null) {
            this.onItemSelectedListener = onItemSelectedListener;
            super.setOnItemSelectedListener(this.onItemSelectedListener);
        } else {
            this.onItemSelectedListener = onItemSelectedListener;
            this.isOnItemSelectedListenerOverride = true;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        AdapterView.OnItemSelectedListener onItemSelectedListener;
        this.lastPosition = i;
        if (this.isSearchable) {
            SoftKeyboardUtil.hideSoftKeyboard(getContext());
            setSearchSelectedPosition(i);
        }
        if (this.hint != null || this.floatingLabelText != null) {
            if (!this.isFloatingLabelVisible && i != -1) {
                showFloatingLabel();
            } else if (this.isFloatingLabelVisible && i == -1 && !this.alwaysShowFloatingLabel) {
                hideFloatingLabel();
            }
        }
        if (!this.isOnItemSelectedListenerOverride || (onItemSelectedListener = this.onItemSelectedListener) == null) {
            return;
        }
        onItemSelectedListener.onItemSelected(adapterView, view, i, j);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
        AdapterView.OnItemSelectedListener onItemSelectedListener;
        if (this.lastPosition != -1) {
            if (this.isFloatingLabelVisible && !this.alwaysShowFloatingLabel) {
                hideFloatingLabel();
            }
            if (!this.isOnItemSelectedListenerOverride || (onItemSelectedListener = this.onItemSelectedListener) == null) {
                return;
            }
            onItemSelectedListener.onNothingSelected(adapterView);
        }
    }

    @Override // com.chivorn.smartmaterialspinner.SearchableSpinnerDialog.OnSearchDialogEventListener
    public void onSearchItemSelected(Object obj, int i) {
        int iIndexOf = this.searchDialogItem.indexOf(obj);
        if (i >= 0) {
            setSelection(iIndexOf);
        }
    }

    @Override // com.chivorn.smartmaterialspinner.SearchableSpinnerDialog.OnSearchDialogEventListener
    public void onSearchableSpinnerDismiss() {
        dismiss();
    }

    public int getBaseColor() {
        return this.baseColor;
    }

    public void setBaseColor(int i) {
        this.baseColor = i;
        this.errorTextPaint.setColor(i);
        this.floatLabelTextPaint.setColor(i);
        this.baseAlpha = this.errorTextPaint.getAlpha();
        invalidate();
    }

    public int getHighlightColor() {
        return this.highlightColor;
    }

    public void setHighlightColor(int i) {
        this.highlightColor = i;
        invalidate();
    }

    public int getHintColor() {
        return this.hintColor;
    }

    public void setHintColor(int i) {
        this.hintColor = i;
        invalidate();
    }

    public int getItemListHintColor() {
        return this.itemListHintColor;
    }

    public void setItemListHintColor(int i) {
        this.itemListHintColor = i;
        invalidate();
    }

    public int getItemListHintBackground() {
        return this.itemListHintBackground;
    }

    public void setItemListHintBackground(int i) {
        this.itemListHintBackground = i;
        invalidate();
    }

    public int getItemListBackground() {
        return this.itemListBackground;
    }

    public void setItemListBackground(int i) {
        this.itemListBackground = i;
        invalidate();
    }

    public float getHintSize() {
        return this.hintSize;
    }

    public void setHintSize(float f) {
        this.hintSize = dpToPx(f);
        updatePadding();
        invalidate();
    }

    public float getErrorTextSize() {
        return this.errorTextSize;
    }

    public void setErrorTextSize(float f) {
        this.errorTextSize = dpToPx(f);
        measureErrorText();
        invalidate();
    }

    public int getErrorTextColor() {
        return this.errorTextColor;
    }

    public void setErrorTextColor(int i) {
        this.errorTextColor = i;
        invalidate();
    }

    /* renamed from: com.chivorn.smartmaterialspinner.SmartMaterialSpinner$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$chivorn$smartmaterialspinner$SmartMaterialSpinner$TextAlignment = new int[TextAlignment.values().length];

        static {
            try {
                $SwitchMap$com$chivorn$smartmaterialspinner$SmartMaterialSpinner$TextAlignment[TextAlignment.ALIGN_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$chivorn$smartmaterialspinner$SmartMaterialSpinner$TextAlignment[TextAlignment.ALIGN_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$chivorn$smartmaterialspinner$SmartMaterialSpinner$TextAlignment[TextAlignment.ALIGN_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private Layout.Alignment getErrorTextLayoutAlignment(TextAlignment textAlignment) {
        int i = AnonymousClass4.$SwitchMap$com$chivorn$smartmaterialspinner$SmartMaterialSpinner$TextAlignment[textAlignment.ordinal()];
        if (i == 1) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (i == 2) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (i == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_NORMAL;
    }

    private TextAlignment getErrorTextAlignment(int i) {
        if (i == 0) {
            return TextAlignment.ALIGN_LEFT;
        }
        if (i == 1) {
            return TextAlignment.ALIGN_CENTER;
        }
        if (i == 2) {
            return TextAlignment.ALIGN_RIGHT;
        }
        return TextAlignment.ALIGN_LEFT;
    }

    public TextAlignment getErrorTextAlignment() {
        return this.errorTextAlignment;
    }

    public void setErrorTextAlignment(TextAlignment textAlignment) {
        this.errorTextAlignment = textAlignment;
        invalidate();
    }

    public int getDisabledColor() {
        return this.disabledColor;
    }

    public void setDisabledColor(int i) {
        this.disabledColor = i;
        invalidate();
    }

    public CharSequence getHint() {
        return this.hint;
    }

    public void setHint(CharSequence charSequence) {
        this.hint = charSequence;
        if (charSequence == null) {
            this.hint = "";
        }
        if (isSpinnerEmpty()) {
            setAdapter(getAdapter());
        }
        invalidate();
    }

    public void setHint(int i) {
        setHint(getResources().getString(i));
    }

    public void setItemView(Integer num) {
        this.itemView = num;
        invalidate();
    }

    public void setDropdownView(Integer num) {
        this.dropdownView = num;
        invalidate();
    }

    public CharSequence getFloatingLabelText() {
        return this.floatingLabelText;
    }

    public void setFloatingLabelText(CharSequence charSequence) {
        this.floatingLabelText = charSequence;
        invalidate();
    }

    public void setFloatingLabelText(int i) {
        setFloatingLabelText(getResources().getString(i));
    }

    public float getFloatingLabelSize() {
        return this.floatingLabelSize;
    }

    public void setFloatingLabelSize(float f) {
        this.floatingLabelSize = dpToPx(f);
        invalidate();
    }

    public int getFloatingLabelColor() {
        return this.floatingLabelColor;
    }

    public void setFloatingLabelColor(int i) {
        this.floatingLabelColor = i;
        invalidate();
    }

    public boolean isMultilineError() {
        return this.isMultilineError;
    }

    public void setMultilineError(boolean z) {
        this.isMultilineError = z;
        invalidate();
    }

    public Typeface getTypeface() {
        return this.typeface;
    }

    public void setTypeface(Typeface typeface) {
        this.typeface = typeface;
        if (typeface != null) {
            this.errorTextPaint.setTypeface(typeface);
            this.floatLabelTextPaint.setTypeface(typeface);
            this.itemTextPaint.setTypeface(typeface);
            setSearchTypeFace(typeface);
        }
        invalidate();
    }

    public boolean isAlignLabel() {
        return this.alignLabel;
    }

    public void setAlignLabel(boolean z) {
        this.alignLabel = z;
        this.rightLeftSpinnerPadding = z ? getResources().getDimensionPixelSize(R.dimen.smsp_right_left_spinner_padding) : 0;
        invalidate();
    }

    public float getArrowSize() {
        return this.arrowSize;
    }

    public void setArrowSize(float f) {
        this.arrowSize = f;
        invalidate();
    }

    public int getArrowColor() {
        return this.arrowColor;
    }

    public void setArrowColor(int i) {
        this.arrowColor = i;
        invalidate();
    }

    public float getUnderlineSize() {
        return this.underlineSize;
    }

    public void setUnderlineSize(float f) {
        this.underlineSize = f;
        invalidate();
    }

    public int getUnderlineColor() {
        return this.underlineColor;
    }

    public void setUnderlineColor(int i) {
        this.underlineColor = i;
        invalidate();
    }

    public boolean isEnableErrorLabel() {
        return this.enableErrorLabel;
    }

    public void setEnableErrorLabel(boolean z) {
        this.enableErrorLabel = z;
        updateBottomPadding();
        invalidate();
    }

    public boolean isEnableFloatingLabel() {
        return this.enableFloatingLabel;
    }

    public void setEnableFloatingLabel(boolean z) {
        this.enableFloatingLabel = z;
        this.extraPaddingTop = z ? this.floatingLabelTopSpacing + this.floatingLabelInsideSpacing + this.floatingLabelBottomSpacing : this.floatingLabelBottomSpacing;
        updateBottomPadding();
        invalidate();
    }

    public boolean isAlwaysShowFloatingLabel() {
        return this.alwaysShowFloatingLabel;
    }

    public void setAlwaysShowFloatingLabel(boolean z) {
        this.alwaysShowFloatingLabel = z;
        invalidate();
    }

    public CharSequence getErrorText() {
        return this.errorText;
    }

    public void setErrorText(CharSequence charSequence) {
        this.errorText = charSequence;
        ObjectAnimator objectAnimator = this.errorLabelAnimator;
        if (objectAnimator != null) {
            objectAnimator.end();
        }
        if (this.isMultilineError) {
            startErrorMultilineAnimator(prepareBottomPadding());
        } else if (needScrollingAnimation()) {
            startErrorScrollingAnimator();
        }
        updateBottomPadding();
        requestLayout();
    }

    public void setErrorText(int i) {
        setErrorText(getResources().getString(i));
    }

    private void measureErrorText() {
        if (this.errorText != null) {
            this.errorTextPaint.setTextSize(this.errorTextSize);
            this.errorTextPaint.getTextBounds(this.errorText.toString(), 0, this.errorText.length(), this.errorTextRect);
            this.errorTextWidth = this.errorTextPaint.measureText(this.errorText.toString());
            this.errorTextHeight = this.errorTextRect.height();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void measureItemText(String str) {
        if (str != null) {
            this.itemTextPaint.getTextBounds(str, 0, str.length(), this.itemTextRect);
            this.itemTextWidth = this.itemTextPaint.measureText(str);
            this.itemTextHeight = this.itemTextRect.height();
        }
    }

    @Override // android.widget.Spinner, android.view.View
    public void setEnabled(boolean z) {
        if (!z) {
            this.isSelected = false;
            invalidate();
        }
        super.setEnabled(z);
    }

    public boolean isRtl() {
        return this.isRtl;
    }

    public void setRtl() {
        this.isRtl = true;
        invalidate();
    }

    public float getItemSize() {
        return this.itemSize;
    }

    public void setItemSize(float f) {
        this.itemSize = dpToPx(f);
        updatePadding();
        invalidate();
    }

    public int getItemColor() {
        return this.itemColor;
    }

    public void setItemColor(int i) {
        this.itemColor = i;
        invalidate();
    }

    public int getItemListColor() {
        return this.itemListColor;
    }

    public void setItemListColor(int i) {
        this.itemListColor = i;
        setSearchListItemColor(this.itemListColor);
        if (this.selectedItemListColor == -16777216 && i != -16777216) {
            this.selectedItemListColor = i;
            setSelectedSearchItemColor(this.selectedItemListColor);
        }
        invalidate();
    }

    public int getSelectedItemListColor() {
        return this.selectedItemListColor;
    }

    public void setSelectedItemListColor(int i) {
        this.selectedItemListColor = i;
        setSelectedSearchItemColor(this.selectedItemListColor);
        invalidate();
    }

    public boolean isSearchable() {
        return this.isSearchable;
    }

    public void setSearchable(boolean z) {
        this.isSearchable = z;
        invalidate();
    }

    public boolean isEnableSearchHeader() {
        return this.isEnableSearchHeader;
    }

    public void setEnableSearchHeader(boolean z) {
        this.isEnableSearchHeader = z;
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setEnableSearchHeader(z);
        }
        invalidate();
    }

    public String getSearchHeaderText() {
        return this.searchHeaderText;
    }

    public void setSearchHeaderText(String str) {
        this.searchHeaderText = str;
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setSearchHeaderText(str);
        }
        invalidate();
    }

    public int getSearchHeaderTextColor() {
        return this.searchHeaderTextColor;
    }

    public void setSearchHeaderTextColor(int i) {
        this.searchHeaderTextColor = i;
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setSearchHeaderTextColor(i);
        }
        invalidate();
    }

    public void setSearchHeaderBackgroundColor(int i) {
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setSearchHeaderBackgroundColor(i);
        }
        invalidate();
    }

    public void setSearchHeaderBackgroundColor(Drawable drawable) {
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setSearchHeaderBackgroundColor(drawable);
        }
        invalidate();
    }

    public String getSearchHint() {
        return this.searchHint;
    }

    public void setSearchBackgroundColor(int i) {
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setSearchBackgroundColor(i);
        }
        invalidate();
    }

    public void setSearchBackgroundColor(Drawable drawable) {
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setSearchBackgroundColor(drawable);
        }
        invalidate();
    }

    public void setSearchListItemBackgroundColor(int i) {
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setSearchListItemBackgroundColor(i);
        }
        invalidate();
    }

    public void setSearchHint(String str) {
        this.searchHint = str;
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setSearchHint(str);
        }
        invalidate();
    }

    public void setSearchTextColor(int i) {
        this.searchTextColor = i;
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setSearchTextColor(i);
        }
        invalidate();
    }

    public void setSearchHintColor(int i) {
        this.searchHintColor = i;
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setSearchHintColor(i);
        }
        invalidate();
    }

    public void setSearchListItemColor(int i) {
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setSearchListItemColor(i);
        }
        invalidate();
    }

    public void setSelectedSearchItemColor(int i) {
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setSelectedSearchItemColor(i);
        }
        invalidate();
    }

    private void setSearchSelectedPosition(int i) {
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setSelectedPosition(i);
        }
        invalidate();
    }

    public void setSearchDialogGravity(int i) {
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setGravity(i);
        }
        invalidate();
    }

    public void setSearchTypeFace(Typeface typeface) {
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setTypeface(typeface);
        }
        invalidate();
    }

    public boolean isEnableDismissSearch() {
        return this.enableDismissSearch;
    }

    public void setEnableDismissSearch(boolean z) {
        this.enableDismissSearch = z;
        enableDismissSearch(z);
        invalidate();
    }

    private void enableDismissSearch(boolean z) {
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setEnableDismissSearch(z);
        }
    }

    public String getDismissSearchText() {
        return this.dismissSearchText;
    }

    public void setDismissSearchText(String str) {
        this.dismissSearchText = str;
        configDismissSearchText(str);
        invalidate();
    }

    private void configDismissSearchText(String str) {
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setDismissSearchText(str);
        }
    }

    public int getDismissSearchColor() {
        return this.dismissSearchColor;
    }

    public void setDismissSearchColor(int i) {
        this.dismissSearchColor = i;
        configDismissSearchColor(i);
        invalidate();
    }

    private void configDismissSearchColor(int i) {
        SearchableSpinnerDialog searchableSpinnerDialog = this.searchableSpinnerDialog;
        if (searchableSpinnerDialog != null) {
            searchableSpinnerDialog.setDismissSearchColor(i);
        }
    }

    public int getArrowPaddingLeft() {
        return this.arrowPaddingLeft;
    }

    public void setArrowPaddingLeft(int i) {
        this.arrowPaddingLeft = dpToPx(i);
        invalidate();
    }

    public int getArrowPaddingTop() {
        return this.arrowPaddingTop;
    }

    public void setArrowPaddingTop(int i) {
        this.arrowPaddingTop = dpToPx(i);
        invalidate();
    }

    public int getArrowPaddingRight() {
        return this.arrowPaddingRight;
    }

    public void setArrowPaddingRight(int i) {
        this.arrowPaddingRight = dpToPx(i);
        invalidate();
    }

    public int getArrowPaddingBottom() {
        return this.arrowPaddingBottom;
    }

    public void setArrowPaddingBottom(int i) {
        this.arrowPaddingBottom = dpToPx(i);
        invalidate();
    }

    public void setArrowPadding(int i, int i2, int i3, int i4) {
        this.arrowPaddingLeft = i;
        this.arrowPaddingTop = i2;
        this.arrowPaddingRight = i3;
        this.arrowPaddingBottom = i4;
        invalidate();
    }

    public void setOnEmptySpinnerClickListener(OnEmptySpinnerClickListener onEmptySpinnerClickListener) {
        this.onEmptySpinnerClickListener = onEmptySpinnerClickListener;
    }

    private boolean isSpinnerClickable() {
        return isSpinnerEmpty() && this.onEmptySpinnerClickListener != null;
    }

    private String getSpinnerId() {
        Drawable.Callback callback = getBackground().getCallback();
        if (callback == null) {
            return null;
        }
        String string = callback.toString();
        return string.substring(string.lastIndexOf("app:id/") + 7, string.length() - 1);
    }

    @Override // android.view.View
    @Deprecated
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
    }

    public void setPaddingSafe(int i, int i2, int i3, int i4) {
        this.innerPaddingRight = i3;
        this.innerPaddingLeft = i;
        this.innerPaddingTop = i2;
        this.innerPaddingBottom = i4;
        updatePadding();
    }

    @Override // androidx.appcompat.widget.AppCompatSpinner, android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // androidx.appcompat.widget.AppCompatSpinner, android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        this.hintAdapter = new HintAdapter(spinnerAdapter, getContext());
        super.setAdapter((SpinnerAdapter) this.hintAdapter);
    }

    public void setItem(List<T> list) {
        this.item = list;
        ArrayAdapter arrayAdapter = new ArrayAdapter(getContext(), this.itemView.intValue(), list);
        arrayAdapter.setDropDownViewResource(this.dropdownView.intValue());
        setAdapter((SpinnerAdapter) arrayAdapter);
        configDropdownWidthAfterDataReady();
        invalidate();
    }

    public List<T> getItem() {
        return this.item;
    }

    @Override // android.widget.AbsSpinner, android.widget.AdapterView
    public SpinnerAdapter getAdapter() {
        HintAdapter hintAdapter = this.hintAdapter;
        if (hintAdapter != null) {
            return hintAdapter.getWrappedAdapter();
        }
        return null;
    }

    private float getFloatingLabelPercent() {
        return this.floatingLabelPercent;
    }

    private void setFloatingLabelPercent(float f) {
        this.floatingLabelPercent = f;
    }

    private int getErrorLabelPosX() {
        return this.errorLabelPosX;
    }

    private void setErrorLabelPosX(int i) {
        this.errorLabelPosX = i;
    }

    private float getCurrentNbErrorLines() {
        return this.currentNbErrorLines;
    }

    private void setCurrentNbErrorLines(float f) {
        this.currentNbErrorLines = f;
        updateBottomPadding();
    }

    public boolean isReSelectable() {
        return this.isReSelectable;
    }

    public void setReSelectable(boolean z) {
        this.isReSelectable = z;
    }

    private class HintAdapter<T> extends BaseAdapter {
        private static final int HINT_TYPE = -1;
        private Context mContext;
        private SpinnerAdapter mSpinnerAdapter;

        public HintAdapter(SpinnerAdapter spinnerAdapter, Context context) {
            this.mSpinnerAdapter = spinnerAdapter;
            this.mContext = context;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            if (Build.VERSION.SDK_INT >= 21) {
                return 1;
            }
            return this.mSpinnerAdapter.getViewTypeCount();
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            if (SmartMaterialSpinner.this.hint != null) {
                i--;
            }
            if (i == -1) {
                return -1;
            }
            return this.mSpinnerAdapter.getItemViewType(i);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int count = this.mSpinnerAdapter.getCount();
            return SmartMaterialSpinner.this.hint != null ? count + 1 : count;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            if (SmartMaterialSpinner.this.hint != null) {
                i--;
            }
            return i == -1 ? SmartMaterialSpinner.this.hint : this.mSpinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            if (SmartMaterialSpinner.this.hint != null) {
                i--;
            }
            if (i == -1) {
                return 0L;
            }
            return this.mSpinnerAdapter.getItemId(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            return buildView(i, view, viewGroup, false);
        }

        @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            return buildView(i, view, viewGroup, true);
        }

        private View buildView(int i, View view, ViewGroup viewGroup, boolean z) {
            if (getItemViewType(i) == -1) {
                if (SmartMaterialSpinner.this.hint != null && !SmartMaterialSpinner.this.hint.toString().isEmpty()) {
                    return getItemView(view, viewGroup, z);
                }
                TextView textView = (TextView) getItemView(view, viewGroup, z);
                textView.setHeight(0);
                textView.setText(SmartMaterialSpinner.this.getResources().getString(R.string.select_item));
                return textView;
            }
            if (view != null && (view.getTag() == null || !(view.getTag() instanceof Integer) || ((Integer) view.getTag()).intValue() == -1)) {
                view = null;
            }
            if (SmartMaterialSpinner.this.hint != null) {
                i--;
            }
            int i2 = i;
            SpinnerAdapter spinnerAdapter = this.mSpinnerAdapter;
            View dropDownView = z ? spinnerAdapter.getDropDownView(i2, view, viewGroup) : spinnerAdapter.getView(i2, view, viewGroup);
            if (dropDownView instanceof TextView) {
                updateSpinnerItemStyle(viewGroup, (TextView) dropDownView, z, false, i2);
            }
            return dropDownView;
        }

        private View getItemView(View view, ViewGroup viewGroup, boolean z) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
            SmartMaterialSpinner smartMaterialSpinner = SmartMaterialSpinner.this;
            TextView textView = (TextView) layoutInflaterFrom.inflate((z ? smartMaterialSpinner.dropdownView : smartMaterialSpinner.itemView).intValue(), viewGroup, false);
            textView.setTag(-1);
            updateSpinnerItemStyle(viewGroup, textView, z, true, -1);
            if (SmartMaterialSpinner.this.isShowing()) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.chivorn.smartmaterialspinner.SmartMaterialSpinner.HintAdapter.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                    }
                });
            }
            return textView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public SpinnerAdapter getWrappedAdapter() {
            return this.mSpinnerAdapter;
        }

        private void updateSpinnerItemStyle(ViewGroup viewGroup, TextView textView, boolean z, boolean z2, int i) {
            textView.setTypeface(SmartMaterialSpinner.this.typeface);
            if (z2) {
                textView.setText(SmartMaterialSpinner.this.hint);
                textView.setTextSize(0, SmartMaterialSpinner.this.hintSize);
                if (z) {
                    if (SmartMaterialSpinner.this.itemListBackground != 0) {
                        viewGroup.setBackgroundColor(SmartMaterialSpinner.this.itemListBackground);
                    }
                    textView.setTextColor(SmartMaterialSpinner.this.itemListHintColor);
                    textView.setBackgroundColor(SmartMaterialSpinner.this.itemListHintBackground);
                    textView.setPadding(textView.getPaddingLeft(), SmartMaterialSpinner.this.dpToPx(12.0f), textView.getPaddingRight(), SmartMaterialSpinner.this.dpToPx(12.0f));
                    return;
                }
                textView.setTextColor(SmartMaterialSpinner.this.isEnabled() ? SmartMaterialSpinner.this.hintColor : SmartMaterialSpinner.this.disabledColor);
                SmartMaterialSpinner.this.measureItemText(textView.getText().toString());
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), (int) (SmartMaterialSpinner.this.arrowPaddingRight + SmartMaterialSpinner.this.itemTextHeight), textView.getPaddingBottom());
                return;
            }
            if (!z) {
                textView.setTextSize(0, SmartMaterialSpinner.this.itemSize);
                textView.setTextColor(SmartMaterialSpinner.this.itemColor);
                SmartMaterialSpinner.this.measureItemText(textView.getText().toString());
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), (int) (SmartMaterialSpinner.this.arrowPaddingRight + SmartMaterialSpinner.this.itemTextHeight), textView.getPaddingBottom());
                return;
            }
            viewGroup.setPadding(0, 0, 0, 0);
            textView.setTextColor(SmartMaterialSpinner.this.itemListColor);
            if (i < 0 || i != SmartMaterialSpinner.this.getSelectedItemPosition()) {
                return;
            }
            textView.setTextColor(SmartMaterialSpinner.this.selectedItemListColor);
        }
    }
}
