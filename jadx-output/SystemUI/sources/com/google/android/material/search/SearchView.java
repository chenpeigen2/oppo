package com.google.android.material.search;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.BackEventCompat;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.android.systemui.R;
import com.google.android.material.R$styleable;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.ContextUtils;
import com.google.android.material.internal.FadeThroughDrawable;
import com.google.android.material.internal.ReversableAnimatedValueInterpolator;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ToolbarUtils;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MaterialBackHandler;
import com.google.android.material.motion.MaterialBackOrchestrator;
import com.google.android.material.motion.MaterialMainContainerBackHelper;
import com.google.android.material.motion.MaterialMainContainerBackHelper$$ExternalSyntheticLambda0;
import com.google.android.material.motion.MaterialMainContainerBackHelper$$ExternalSyntheticLambda1;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.AttachedBehavior, MaterialBackHandler {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean animatedMenuItems;
    public boolean animatedNavigationIcon;
    public boolean autoShowKeyboard;
    public final boolean backHandlingEnabled;
    public final MaterialBackOrchestrator backOrchestrator;
    public final int backgroundColor;
    public final View backgroundView;
    public Map childImportantForAccessibilityMap;
    public final ImageButton clearButton;
    public final TouchObserverFrameLayout contentContainer;
    public TransitionState currentTransitionState;
    public final EditText editText;
    public final ElevationOverlayProvider elevationOverlayProvider;
    public final FrameLayout headerContainer;
    public final boolean layoutInflated;
    public final ClippableRoundedCornerLayout rootView;
    public SearchBar searchBar;
    public final TextView searchPrefix;
    public final SearchViewAnimationHelper searchViewAnimationHelper;
    public int softInputMode;
    public final View statusBarSpacer;
    public boolean statusBarSpacerEnabledOverride;
    public final MaterialToolbar toolbar;
    public final Set transitionListeners;
    public boolean useWindowInsetsController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.material.search.SearchView$1, reason: invalid class name */
    public final class AnonymousClass1 implements TextWatcher {
        public /* synthetic */ SearchView this$0;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.this$0.clearButton.setVisibility(charSequence.length() > 0 ? 0 : 8);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransitionState {
        public static final /* synthetic */ TransitionState[] $VALUES;
        public static final TransitionState HIDDEN;
        public static final TransitionState HIDING;
        public static final TransitionState SHOWING;
        public static final TransitionState SHOWN;

        static {
            TransitionState transitionState = new TransitionState("HIDING", 0);
            HIDING = transitionState;
            TransitionState transitionState2 = new TransitionState("HIDDEN", 1);
            HIDDEN = transitionState2;
            TransitionState transitionState3 = new TransitionState("SHOWING", 2);
            SHOWING = transitionState3;
            TransitionState transitionState4 = new TransitionState("SHOWN", 3);
            SHOWN = transitionState4;
            $VALUES = new TransitionState[]{transitionState, transitionState2, transitionState3, transitionState4};
        }

        public static TransitionState valueOf(String str) {
            return (TransitionState) Enum.valueOf(TransitionState.class, str);
        }

        public static TransitionState[] values() {
            return (TransitionState[]) $VALUES.clone();
        }
    }

    public static void $r8$lambda$lg1Kf9luTqvuNNQuLqehlYyGOi8(SearchView searchView, WindowInsetsCompat windowInsetsCompat) {
        int i = windowInsetsCompat.mImpl.getInsets(647).top;
        searchView.setUpStatusBarSpacer(i);
        if (searchView.statusBarSpacerEnabledOverride) {
            return;
        }
        searchView.setStatusBarSpacerEnabledInternal(i > 0);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i, R.style.Widget_Material3_SearchView), attributeSet, i);
        this.backOrchestrator = new MaterialBackOrchestrator(this, this);
        this.transitionListeners = new LinkedHashSet();
        this.softInputMode = 16;
        this.currentTransitionState = TransitionState.HIDDEN;
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.SearchView, i, R.style.Widget_Material3_SearchView, new int[0]);
        this.backgroundColor = typedArrayObtainStyledAttributes.getColor(11, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(16, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        String string = typedArrayObtainStyledAttributes.getString(3);
        String string2 = typedArrayObtainStyledAttributes.getString(4);
        String string3 = typedArrayObtainStyledAttributes.getString(24);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(27, false);
        this.animatedNavigationIcon = typedArrayObtainStyledAttributes.getBoolean(8, true);
        this.animatedMenuItems = typedArrayObtainStyledAttributes.getBoolean(7, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.autoShowKeyboard = typedArrayObtainStyledAttributes.getBoolean(9, true);
        this.backHandlingEnabled = typedArrayObtainStyledAttributes.getBoolean(10, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_view, this);
        this.layoutInflated = true;
        View viewFindViewById = findViewById(R.id.open_search_view_scrim);
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) findViewById(R.id.open_search_view_root);
        this.rootView = clippableRoundedCornerLayout;
        this.backgroundView = findViewById(R.id.open_search_view_background);
        View viewFindViewById2 = findViewById(R.id.open_search_view_status_bar_spacer);
        this.statusBarSpacer = viewFindViewById2;
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.open_search_view_header_container);
        this.headerContainer = frameLayout;
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.open_search_view_toolbar_container);
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.open_search_view_toolbar);
        this.toolbar = materialToolbar;
        Toolbar toolbar = (Toolbar) findViewById(R.id.open_search_view_dummy_toolbar);
        TextView textView = (TextView) findViewById(R.id.open_search_view_search_prefix);
        this.searchPrefix = textView;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.open_search_view_text_container);
        EditText editText = (EditText) findViewById(R.id.open_search_view_edit_text);
        this.editText = editText;
        ImageButton imageButton = (ImageButton) findViewById(R.id.open_search_view_clear_button);
        this.clearButton = imageButton;
        View viewFindViewById3 = findViewById(R.id.open_search_view_divider);
        TouchObserverFrameLayout touchObserverFrameLayout = (TouchObserverFrameLayout) findViewById(R.id.open_search_view_content_container);
        this.contentContainer = touchObserverFrameLayout;
        SearchViewAnimationHelper searchViewAnimationHelper = new SearchViewAnimationHelper();
        searchViewAnimationHelper.searchView = this;
        searchViewAnimationHelper.scrim = viewFindViewById;
        searchViewAnimationHelper.rootView = clippableRoundedCornerLayout;
        searchViewAnimationHelper.headerContainer = frameLayout;
        searchViewAnimationHelper.toolbarContainer = frameLayout2;
        searchViewAnimationHelper.toolbar = materialToolbar;
        searchViewAnimationHelper.dummyToolbar = toolbar;
        searchViewAnimationHelper.searchPrefix = textView;
        searchViewAnimationHelper.editText = editText;
        searchViewAnimationHelper.clearButton = imageButton;
        searchViewAnimationHelper.divider = viewFindViewById3;
        searchViewAnimationHelper.contentContainer = touchObserverFrameLayout;
        searchViewAnimationHelper.textContainer = linearLayout;
        MaterialMainContainerBackHelper materialMainContainerBackHelper = new MaterialMainContainerBackHelper(clippableRoundedCornerLayout);
        Resources resources = clippableRoundedCornerLayout.getResources();
        materialMainContainerBackHelper.minEdgeGap = resources.getDimension(R.dimen.m3_back_progress_main_container_min_edge_gap);
        materialMainContainerBackHelper.maxTranslationY = resources.getDimension(R.dimen.m3_back_progress_main_container_max_translation_y);
        VarHandle.storeStoreFence();
        searchViewAnimationHelper.backHelper = materialMainContainerBackHelper;
        VarHandle.storeStoreFence();
        this.searchViewAnimationHelper = searchViewAnimationHelper;
        this.elevationOverlayProvider = new ElevationOverlayProvider(context2);
        clippableRoundedCornerLayout.setOnTouchListener(new SearchView$$ExternalSyntheticLambda5());
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        setUpHeaderLayout(resourceId);
        setSearchPrefixText(string3);
        if (resourceId2 != -1) {
            editText.setTextAppearance(resourceId2);
        }
        editText.setText(string);
        editText.setHint(string2);
        if (z2) {
            materialToolbar.setNavigationIcon((Drawable) null);
        } else {
            SearchView$$ExternalSyntheticLambda3 searchView$$ExternalSyntheticLambda3 = new SearchView$$ExternalSyntheticLambda3(2);
            searchView$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            materialToolbar.setNavigationOnClickListener(searchView$$ExternalSyntheticLambda3);
            if (z) {
                DrawerArrowDrawable drawerArrowDrawable = new DrawerArrowDrawable(getContext());
                drawerArrowDrawable.setColor(MaterialColors.resolveColor(getContext(), MaterialAttributes.resolveTypedValueOrThrow(R.attr.colorOnSurface, this)));
                materialToolbar.setNavigationIcon(drawerArrowDrawable);
            }
        }
        SearchView$$ExternalSyntheticLambda3 searchView$$ExternalSyntheticLambda32 = new SearchView$$ExternalSyntheticLambda3(1);
        searchView$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        imageButton.setOnClickListener(searchView$$ExternalSyntheticLambda32);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        editText.addTextChangedListener(anonymousClass1);
        SearchView$$ExternalSyntheticLambda6 searchView$$ExternalSyntheticLambda6 = new SearchView$$ExternalSyntheticLambda6();
        searchView$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        touchObserverFrameLayout.setOnTouchListener(searchView$$ExternalSyntheticLambda6);
        SearchView$$ExternalSyntheticLambda1 searchView$$ExternalSyntheticLambda1 = new SearchView$$ExternalSyntheticLambda1();
        searchView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ViewUtils.doOnApplyWindowInsets(materialToolbar, searchView$$ExternalSyntheticLambda1);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById3.getLayoutParams();
        int i2 = marginLayoutParams.leftMargin;
        int i3 = marginLayoutParams.rightMargin;
        SearchView$$ExternalSyntheticLambda0 searchView$$ExternalSyntheticLambda0 = new SearchView$$ExternalSyntheticLambda0();
        searchView$$ExternalSyntheticLambda0.f$0 = marginLayoutParams;
        searchView$$ExternalSyntheticLambda0.f$1 = i2;
        searchView$$ExternalSyntheticLambda0.f$2 = i3;
        VarHandle.storeStoreFence();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(viewFindViewById3, searchView$$ExternalSyntheticLambda0);
        setUpStatusBarSpacer(getStatusBarHeight());
        SearchView$$ExternalSyntheticLambda1 searchView$$ExternalSyntheticLambda12 = new SearchView$$ExternalSyntheticLambda1();
        searchView$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(viewFindViewById2, searchView$$ExternalSyntheticLambda12);
    }

    private Window getActivityWindow() {
        Activity activity = ContextUtils.getActivity(getContext());
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.searchBar;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(R.dimen.m3_searchview_elevation);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z) {
        this.statusBarSpacer.setVisibility(z ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f) {
        ElevationOverlayProvider elevationOverlayProvider = this.elevationOverlayProvider;
        if (elevationOverlayProvider == null || this.backgroundView == null) {
            return;
        }
        this.backgroundView.setBackgroundColor(elevationOverlayProvider.compositeOverlayIfNeeded(f, this.backgroundColor));
    }

    private void setUpHeaderLayout(int i) {
        if (i != -1) {
            this.headerContainer.addView(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this.headerContainer, false));
            this.headerContainer.setVisibility(0);
        }
    }

    private void setUpStatusBarSpacer(int i) {
        if (this.statusBarSpacer.getLayoutParams().height != i) {
            this.statusBarSpacer.getLayoutParams().height = i;
            this.statusBarSpacer.requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.layoutInflated) {
            this.contentContainer.addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    public final void cancelBackProgress() {
        if (isHiddenOrHiding() || this.searchBar == null) {
            return;
        }
        SearchViewAnimationHelper searchViewAnimationHelper = this.searchViewAnimationHelper;
        MaterialMainContainerBackHelper materialMainContainerBackHelper = searchViewAnimationHelper.backHelper;
        SearchBar searchBar = searchViewAnimationHelper.searchBar;
        if (materialMainContainerBackHelper.onCancelBackProgress() != null) {
            AnimatorSet animatorSetCreateResetScaleAndTranslationAnimator = materialMainContainerBackHelper.createResetScaleAndTranslationAnimator(searchBar);
            View view = materialMainContainerBackHelper.view;
            if (view instanceof ClippableRoundedCornerLayout) {
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) view;
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new MaterialMainContainerBackHelper$$ExternalSyntheticLambda0(), clippableRoundedCornerLayout.getCornerRadii(), materialMainContainerBackHelper.getExpandedCornerRadii());
                MaterialMainContainerBackHelper$$ExternalSyntheticLambda1 materialMainContainerBackHelper$$ExternalSyntheticLambda1 = new MaterialMainContainerBackHelper$$ExternalSyntheticLambda1();
                materialMainContainerBackHelper$$ExternalSyntheticLambda1.f$0 = clippableRoundedCornerLayout;
                VarHandle.storeStoreFence();
                valueAnimatorOfObject.addUpdateListener(materialMainContainerBackHelper$$ExternalSyntheticLambda1);
                animatorSetCreateResetScaleAndTranslationAnimator.playTogether(valueAnimatorOfObject);
            }
            animatorSetCreateResetScaleAndTranslationAnimator.setDuration(materialMainContainerBackHelper.cancelDuration);
            animatorSetCreateResetScaleAndTranslationAnimator.start();
            materialMainContainerBackHelper.initialTouchY = 0.0f;
            materialMainContainerBackHelper.initialHideToClipBounds = null;
            materialMainContainerBackHelper.initialHideFromClipBounds = null;
        }
        AnimatorSet animatorSet = searchViewAnimationHelper.backProgressAnimatorSet;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        searchViewAnimationHelper.backProgressAnimatorSet = null;
    }

    public final void clearFocusAndHideKeyboard() {
        EditText editText = this.editText;
        SearchView$$ExternalSyntheticLambda4 searchView$$ExternalSyntheticLambda4 = new SearchView$$ExternalSyntheticLambda4(2);
        searchView$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        editText.post(searchView$$ExternalSyntheticLambda4);
    }

    public MaterialMainContainerBackHelper getBackHelper() {
        return this.searchViewAnimationHelper.getBackHelper();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    public CoordinatorLayout.Behavior getBehavior() {
        return new Behavior();
    }

    public TransitionState getCurrentTransitionState() {
        return this.currentTransitionState;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_arrow_back_black_24;
    }

    public EditText getEditText() {
        return this.editText;
    }

    public CharSequence getHint() {
        return this.editText.getHint();
    }

    public TextView getSearchPrefix() {
        return this.searchPrefix;
    }

    public CharSequence getSearchPrefixText() {
        return this.searchPrefix.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.softInputMode;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.editText.getText();
    }

    public Toolbar getToolbar() {
        return this.toolbar;
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    public final void handleBackInvoked() {
        if (isHiddenOrHiding()) {
            return;
        }
        SearchViewAnimationHelper searchViewAnimationHelper = this.searchViewAnimationHelper;
        MaterialMainContainerBackHelper materialMainContainerBackHelper = searchViewAnimationHelper.backHelper;
        BackEventCompat backEventCompat = materialMainContainerBackHelper.backEvent;
        materialMainContainerBackHelper.backEvent = null;
        if (this.searchBar == null || backEventCompat == null) {
            hide();
            return;
        }
        long totalDuration = searchViewAnimationHelper.hide().getTotalDuration();
        MaterialMainContainerBackHelper materialMainContainerBackHelper2 = searchViewAnimationHelper.backHelper;
        AnimatorSet animatorSetCreateResetScaleAndTranslationAnimator = materialMainContainerBackHelper2.createResetScaleAndTranslationAnimator(searchViewAnimationHelper.searchBar);
        animatorSetCreateResetScaleAndTranslationAnimator.setDuration(totalDuration);
        animatorSetCreateResetScaleAndTranslationAnimator.start();
        materialMainContainerBackHelper2.initialTouchY = 0.0f;
        materialMainContainerBackHelper2.initialHideToClipBounds = null;
        materialMainContainerBackHelper2.initialHideFromClipBounds = null;
        if (searchViewAnimationHelper.backProgressAnimatorSet != null) {
            searchViewAnimationHelper.getButtonsTranslationAnimator(false).start();
            searchViewAnimationHelper.backProgressAnimatorSet.resume();
        }
        searchViewAnimationHelper.backProgressAnimatorSet = null;
    }

    public final void hide() {
        if (this.currentTransitionState.equals(TransitionState.HIDDEN) || this.currentTransitionState.equals(TransitionState.HIDING)) {
            return;
        }
        SearchBar searchBar = this.searchBar;
        if (searchBar == null || !searchBar.isAttachedToWindow()) {
            this.searchViewAnimationHelper.hide();
            return;
        }
        this.searchBar.setPlaceholderText(this.editText.getText().toString());
        SearchBar searchBar2 = this.searchBar;
        SearchViewAnimationHelper searchViewAnimationHelper = this.searchViewAnimationHelper;
        Objects.requireNonNull(searchViewAnimationHelper);
        SearchView$$ExternalSyntheticLambda4 searchView$$ExternalSyntheticLambda4 = new SearchView$$ExternalSyntheticLambda4(3);
        searchView$$ExternalSyntheticLambda4.f$0 = searchViewAnimationHelper;
        VarHandle.storeStoreFence();
        searchBar2.post(searchView$$ExternalSyntheticLambda4);
    }

    public final boolean isAdjustNothingSoftInputMode() {
        return this.softInputMode == 48;
    }

    public final boolean isHiddenOrHiding() {
        return this.currentTransitionState.equals(TransitionState.HIDDEN) || this.currentTransitionState.equals(TransitionState.HIDING);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.setParentAbsoluteElevation(this);
        TransitionState currentTransitionState = getCurrentTransitionState();
        if (currentTransitionState == TransitionState.SHOWN) {
            setModalForAccessibility(true);
        } else if (currentTransitionState == TransitionState.HIDDEN) {
            setModalForAccessibility(false);
        }
        updateListeningForBackCallbacks(currentTransitionState);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setModalForAccessibility(false);
        MaterialBackOrchestrator materialBackOrchestrator = this.backOrchestrator;
        materialBackOrchestrator.backCallbackDelegate.stopListeningForBackCallbacks(materialBackOrchestrator.view);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.softInputMode = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setText(savedState.text);
        setVisible(savedState.visibility == 0);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Editable text = getText();
        savedState.text = text == null ? null : text.toString();
        savedState.visibility = this.rootView.getVisibility();
        return savedState;
    }

    public final void requestFocusAndShowKeyboardIfNeeded() {
        if (this.autoShowKeyboard) {
            EditText editText = this.editText;
            SearchView$$ExternalSyntheticLambda4 searchView$$ExternalSyntheticLambda4 = new SearchView$$ExternalSyntheticLambda4(1);
            searchView$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            editText.postDelayed(searchView$$ExternalSyntheticLambda4, 100L);
        }
    }

    public void setAnimatedNavigationIcon(boolean z) {
        this.animatedNavigationIcon = z;
    }

    public void setAutoShowKeyboard(boolean z) {
        this.autoShowKeyboard = z;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        setUpBackgroundViewElevationOverlay(f);
    }

    public void setHint(CharSequence charSequence) {
        this.editText.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z) {
        this.animatedMenuItems = z;
    }

    public void setModalForAccessibility(boolean z) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z) {
            this.childImportantForAccessibilityMap = new HashMap(viewGroup.getChildCount());
        }
        updateChildImportantForAccessibility(viewGroup, z);
        if (z) {
            return;
        }
        this.childImportantForAccessibilityMap = null;
    }

    public void setOnMenuItemClickListener(Toolbar.OnMenuItemClickListener onMenuItemClickListener) {
        this.toolbar.setOnMenuItemClickListener(onMenuItemClickListener);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        this.searchPrefix.setText(charSequence);
        this.searchPrefix.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z) {
        this.statusBarSpacerEnabledOverride = true;
        setStatusBarSpacerEnabledInternal(z);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.editText.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z) {
        this.toolbar.setTouchscreenBlocksFocus(z);
    }

    public final void setTransitionState(TransitionState transitionState, boolean z) {
        if (this.currentTransitionState.equals(transitionState)) {
            return;
        }
        TransitionState transitionState2 = TransitionState.HIDDEN;
        if (z) {
            if (transitionState == TransitionState.SHOWN) {
                setModalForAccessibility(true);
            } else if (transitionState == transitionState2) {
                setModalForAccessibility(false);
            }
        }
        this.currentTransitionState = transitionState;
        Iterator it = new LinkedHashSet(this.transitionListeners).iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        updateListeningForBackCallbacks(transitionState);
        SearchBar searchBar = this.searchBar;
        if (searchBar == null || transitionState != transitionState2) {
            return;
        }
        searchBar.sendAccessibilityEvent(8);
    }

    public void setUseWindowInsetsController(boolean z) {
        this.useWindowInsetsController = z;
    }

    public void setVisible(boolean z) {
        boolean z2 = this.rootView.getVisibility() == 0;
        this.rootView.setVisibility(z ? 0 : 8);
        updateNavigationIconProgressIfNeeded();
        setTransitionState(z ? TransitionState.SHOWN : TransitionState.HIDDEN, z2 != z);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.searchBar = searchBar;
        this.searchViewAnimationHelper.setSearchBar(searchBar);
        if (searchBar != null) {
            int i = 0;
            SearchView$$ExternalSyntheticLambda3 searchView$$ExternalSyntheticLambda3 = new SearchView$$ExternalSyntheticLambda3(i);
            searchView$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            searchBar.setOnClickListener(searchView$$ExternalSyntheticLambda3);
            try {
                SearchView$$ExternalSyntheticLambda4 searchView$$ExternalSyntheticLambda4 = new SearchView$$ExternalSyntheticLambda4(i);
                searchView$$ExternalSyntheticLambda4.f$0 = this;
                VarHandle.storeStoreFence();
                searchBar.setHandwritingDelegatorCallback(searchView$$ExternalSyntheticLambda4);
                this.editText.setIsHandwritingDelegate(true);
            } catch (LinkageError unused) {
            }
        }
        MaterialToolbar materialToolbar = this.toolbar;
        if (materialToolbar != null && !(materialToolbar.getNavigationIcon() instanceof DrawerArrowDrawable)) {
            int defaultNavigationIconResource = getDefaultNavigationIconResource();
            if (this.searchBar == null) {
                this.toolbar.setNavigationIcon(defaultNavigationIconResource);
            } else {
                Drawable drawableMutate = AppCompatResources.getDrawable(getContext(), defaultNavigationIconResource).mutate();
                if (this.toolbar.getNavigationIconTint() != null) {
                    drawableMutate.setTint(this.toolbar.getNavigationIconTint().intValue());
                }
                drawableMutate.setLayoutDirection(getLayoutDirection());
                this.toolbar.setNavigationIcon(new FadeThroughDrawable(this.searchBar.getNavigationIcon(), drawableMutate));
                updateNavigationIconProgressIfNeeded();
            }
        }
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        updateListeningForBackCallbacks(getCurrentTransitionState());
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    public final void startBackProgress(BackEventCompat backEventCompat) {
        SearchBar searchBar;
        if (isHiddenOrHiding() || (searchBar = this.searchBar) == null) {
            return;
        }
        searchBar.setPlaceholderText(this.editText.getText().toString());
        SearchViewAnimationHelper searchViewAnimationHelper = this.searchViewAnimationHelper;
        MaterialMainContainerBackHelper materialMainContainerBackHelper = searchViewAnimationHelper.backHelper;
        SearchBar searchBar2 = searchViewAnimationHelper.searchBar;
        materialMainContainerBackHelper.backEvent = backEventCompat;
        materialMainContainerBackHelper.startBackProgress(backEventCompat.getTouchY(), searchBar2);
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    public final void updateBackProgress(BackEventCompat backEventCompat) {
        if (isHiddenOrHiding() || this.searchBar == null) {
            return;
        }
        SearchViewAnimationHelper searchViewAnimationHelper = this.searchViewAnimationHelper;
        SearchView searchView = searchViewAnimationHelper.searchView;
        if (backEventCompat.getProgress() <= 0.0f) {
            return;
        }
        MaterialMainContainerBackHelper materialMainContainerBackHelper = searchViewAnimationHelper.backHelper;
        SearchBar searchBar = searchViewAnimationHelper.searchBar;
        float cornerSize = searchBar.getCornerSize();
        if (materialMainContainerBackHelper.backEvent == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        BackEventCompat backEventCompat2 = materialMainContainerBackHelper.backEvent;
        materialMainContainerBackHelper.backEvent = backEventCompat;
        if (backEventCompat2 != null) {
            if (searchBar.getVisibility() != 4) {
                searchBar.setVisibility(4);
            }
            materialMainContainerBackHelper.updateBackProgress(backEventCompat.getProgress(), backEventCompat.getSwipeEdge() == 0, backEventCompat.getTouchY(), cornerSize);
        }
        AnimatorSet animatorSet = searchViewAnimationHelper.backProgressAnimatorSet;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (backEventCompat.getProgress() * searchViewAnimationHelper.backProgressAnimatorSet.getDuration()));
            return;
        }
        if (searchView.isAdjustNothingSoftInputMode()) {
            searchView.clearFocusAndHideKeyboard();
        }
        if (searchView.animatedNavigationIcon) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            searchViewAnimationHelper.addBackButtonProgressAnimatorIfNeeded(animatorSet2);
            animatorSet2.setDuration(250L);
            animatorSet2.setInterpolator(ReversableAnimatedValueInterpolator.of(false, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
            searchViewAnimationHelper.backProgressAnimatorSet = animatorSet2;
            animatorSet2.start();
            searchViewAnimationHelper.backProgressAnimatorSet.pause();
        }
    }

    public final void updateChildImportantForAccessibility(ViewGroup viewGroup, boolean z) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != this) {
                if (childAt.findViewById(this.rootView.getId()) != null) {
                    updateChildImportantForAccessibility((ViewGroup) childAt, z);
                } else {
                    Map map = this.childImportantForAccessibilityMap;
                    if (z) {
                        map.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        childAt.setImportantForAccessibility(4);
                    } else if (map != null && map.containsKey(childAt)) {
                        childAt.setImportantForAccessibility(((Integer) this.childImportantForAccessibilityMap.get(childAt)).intValue());
                    }
                }
            }
        }
    }

    public final void updateListeningForBackCallbacks(TransitionState transitionState) {
        if (this.searchBar == null || !this.backHandlingEnabled) {
            return;
        }
        if (transitionState.equals(TransitionState.SHOWN)) {
            MaterialBackOrchestrator materialBackOrchestrator = this.backOrchestrator;
            materialBackOrchestrator.backCallbackDelegate.startListeningForBackCallbacks(materialBackOrchestrator.backHandler, materialBackOrchestrator.view, false);
        } else if (transitionState.equals(TransitionState.HIDDEN)) {
            MaterialBackOrchestrator materialBackOrchestrator2 = this.backOrchestrator;
            materialBackOrchestrator2.backCallbackDelegate.stopListeningForBackCallbacks(materialBackOrchestrator2.view);
        }
    }

    public final void updateNavigationIconProgressIfNeeded() {
        ImageButton navigationIconButton = ToolbarUtils.getNavigationIconButton(this.toolbar);
        if (navigationIconButton == null) {
            return;
        }
        int i = this.rootView.getVisibility() == 0 ? 1 : 0;
        Drawable drawable = navigationIconButton.getDrawable();
        if (drawable instanceof DrawerArrowDrawable) {
            ((DrawerArrowDrawable) drawable).setProgress(i);
        }
        if (drawable instanceof FadeThroughDrawable) {
            ((FadeThroughDrawable) drawable).setProgress(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Behavior extends CoordinatorLayout.Behavior {
        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            SearchView searchView = (SearchView) view;
            if (searchView.searchBar != null || !(view2 instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view2);
            return false;
        }

        public Behavior() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public String text;
        public int visibility;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.text = parcel.readString();
            this.visibility = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.text);
            parcel.writeInt(this.visibility);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.google.android.material.search.SearchView$SavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        }
    }

    public void setHint(int i) {
        this.editText.setHint(i);
    }

    public void setText(int i) {
        this.editText.setText(i);
    }

    public void setTransitionState(TransitionState transitionState) {
        setTransitionState(transitionState, true);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchViewStyle);
    }

    public SearchView(Context context) {
        this(context, null);
    }
}
