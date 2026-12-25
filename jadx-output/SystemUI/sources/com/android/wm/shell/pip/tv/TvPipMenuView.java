package com.android.wm.shell.pip.tv;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.PathShape;
import android.os.Handler;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.widget.LinearLayoutManager;
import com.android.internal.widget.RecyclerView;
import com.android.wm.shell.R;
import com.android.wm.shell.common.TvWindowMenuActionButton;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip.tv.TvPipActionsProvider;
import com.android.wm.shell.pip.tv.TvPipMenuController;
import com.android.wm.shell.pip.tv.TvPipMenuEduTextDrawer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipMenuView extends FrameLayout implements TvPipActionsProvider.Listener, TvPipMenuEduTextDrawer.Listener {
    private static final String TAG = "TvPipMenuView";
    private final TvWindowMenuActionButton mA11yDoneButton;
    private final AccessibilityManager mA11yManager;
    private final RecyclerView mActionButtonsRecyclerView;
    private final ImageView mArrowDown;
    private final int mArrowElevation;
    private final ImageView mArrowLeft;
    private final ImageView mArrowRight;
    private final ImageView mArrowUp;
    private final LinearLayoutManager mButtonLayoutManager;
    private final int mButtonStartEndOffset;

    @TvPipMenuController.TvPipMenuMode
    private int mCurrentMenuMode;
    private final Rect mCurrentPipBounds;
    private int mCurrentPipGravity;
    private final View mDimLayer;
    private final ViewGroup mEduTextContainer;
    private final TvPipMenuEduTextDrawer mEduTextDrawer;
    private final Listener mListener;
    private final Handler mMainHandler;
    private final View mMenuFrameView;
    private final View mPipBackground;
    private final View mPipFrameView;
    private final int mPipMenuBorderWidth;
    private final int mPipMenuFadeAnimationDuration;
    private final int mPipMenuOuterSpace;
    private final View mPipView;
    private final RecyclerViewAdapter mRecyclerViewAdapter;
    private final int mResizeAnimationDuration;
    private final TvPipActionsProvider mTvPipActionsProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    interface Listener {
        void onCloseEduText();

        void onCloseEduTextMenuBoundsChange();

        void onExitCurrentMenuMode();

        void onPipMovement(int i);

        void onUserInteracting();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class RecyclerViewAdapter extends RecyclerView.Adapter<ButtonViewHolder> {
        private final List<TvPipAction> mActionList;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class ButtonViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
            TvWindowMenuActionButton mButton;

            public ButtonViewHolder(View view) {
                super(view);
                TvWindowMenuActionButton tvWindowMenuActionButton = (TvWindowMenuActionButton) view;
                this.mButton = tvWindowMenuActionButton;
                tvWindowMenuActionButton.setOnClickListener(this);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TvPipAction tvPipAction = (TvPipAction) RecyclerViewAdapter.this.mActionList.get(TvPipMenuView.this.mActionButtonsRecyclerView.getChildLayoutPosition(view));
                if (tvPipAction != null) {
                    tvPipAction.executeAction();
                }
            }
        }

        public RecyclerViewAdapter(List<TvPipAction> list) {
            this.mActionList = list;
        }

        public int getItemCount() {
            return this.mActionList.size();
        }

        public void onBindViewHolder(ButtonViewHolder buttonViewHolder, int i) {
            this.mActionList.get(i).populateButton(buttonViewHolder.mButton, TvPipMenuView.this.mMainHandler);
        }

        public ButtonViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new ButtonViewHolder(new TvWindowMenuActionButton(((FrameLayout) TvPipMenuView.this).mContext));
        }
    }

    public TvPipMenuView(Context context, Handler handler, Listener listener, TvPipActionsProvider tvPipActionsProvider) throws Resources.NotFoundException {
        super(context, null, 0, 0);
        this.mCurrentMenuMode = 0;
        this.mCurrentPipBounds = new Rect();
        FrameLayout.inflate(context, R.layout.tv_pip_menu, this);
        this.mMainHandler = handler;
        this.mListener = listener;
        this.mA11yManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
        RecyclerView recyclerViewFindViewById = findViewById(R.id.tv_pip_menu_action_buttons);
        this.mActionButtonsRecyclerView = recyclerViewFindViewById;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(((FrameLayout) this).mContext);
        this.mButtonLayoutManager = linearLayoutManager;
        recyclerViewFindViewById.setLayoutManager(linearLayoutManager);
        recyclerViewFindViewById.setPreserveFocusAfterLayout(true);
        this.mTvPipActionsProvider = tvPipActionsProvider;
        RecyclerViewAdapter recyclerViewAdapter = new RecyclerViewAdapter(tvPipActionsProvider.getActionsList());
        this.mRecyclerViewAdapter = recyclerViewAdapter;
        recyclerViewFindViewById.setAdapter(recyclerViewAdapter);
        tvPipActionsProvider.addListener(this);
        this.mMenuFrameView = findViewById(R.id.tv_pip_menu_frame);
        this.mPipFrameView = findViewById(R.id.tv_pip_border);
        this.mPipView = findViewById(R.id.tv_pip);
        this.mPipBackground = findViewById(R.id.tv_pip_menu_background);
        this.mDimLayer = findViewById(R.id.tv_pip_menu_dim_layer);
        this.mArrowUp = (ImageView) findViewById(R.id.tv_pip_menu_arrow_up);
        this.mArrowRight = (ImageView) findViewById(R.id.tv_pip_menu_arrow_right);
        this.mArrowDown = (ImageView) findViewById(R.id.tv_pip_menu_arrow_down);
        this.mArrowLeft = (ImageView) findViewById(R.id.tv_pip_menu_arrow_left);
        this.mA11yDoneButton = (TvWindowMenuActionButton) findViewById(R.id.tv_pip_menu_done_button);
        Resources resources = context.getResources();
        this.mResizeAnimationDuration = resources.getInteger(R.integer.config_pipResizeAnimationDuration);
        this.mPipMenuFadeAnimationDuration = resources.getInteger(R.integer.tv_window_menu_fade_animation_duration);
        this.mPipMenuOuterSpace = resources.getDimensionPixelSize(R.dimen.pip_menu_outer_space);
        this.mPipMenuBorderWidth = resources.getDimensionPixelSize(R.dimen.pip_menu_border_width);
        this.mArrowElevation = resources.getDimensionPixelSize(R.dimen.pip_menu_arrow_elevation);
        this.mButtonStartEndOffset = resources.getDimensionPixelSize(R.dimen.pip_menu_button_start_end_offset);
        initMoveArrows();
        TvPipMenuEduTextDrawer tvPipMenuEduTextDrawer = new TvPipMenuEduTextDrawer(((FrameLayout) this).mContext, handler, this);
        this.mEduTextDrawer = tvPipMenuEduTextDrawer;
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.tv_pip_menu_edu_text_container);
        this.mEduTextContainer = viewGroup;
        viewGroup.addView(tvPipMenuEduTextDrawer);
    }

    private void animateAlphaTo(float f, View view) {
        if (view.getAlpha() == f) {
            return;
        }
        ViewPropertyAnimator duration = view.animate().alpha(f).setInterpolator(f == 0.0f ? TvPipInterpolators.EXIT : TvPipInterpolators.ENTER).setDuration(this.mPipMenuFadeAnimationDuration);
        TvPipMenuView$$ExternalSyntheticLambda3 tvPipMenuView$$ExternalSyntheticLambda3 = new TvPipMenuView$$ExternalSyntheticLambda3(0);
        tvPipMenuView$$ExternalSyntheticLambda3.f$0 = f;
        tvPipMenuView$$ExternalSyntheticLambda3.f$1 = view;
        VarHandle.storeStoreFence();
        ViewPropertyAnimator viewPropertyAnimatorWithStartAction = duration.withStartAction(tvPipMenuView$$ExternalSyntheticLambda3);
        TvPipMenuView$$ExternalSyntheticLambda3 tvPipMenuView$$ExternalSyntheticLambda32 = new TvPipMenuView$$ExternalSyntheticLambda3(1);
        tvPipMenuView$$ExternalSyntheticLambda32.f$0 = f;
        tvPipMenuView$$ExternalSyntheticLambda32.f$1 = view;
        VarHandle.storeStoreFence();
        viewPropertyAnimatorWithStartAction.withEndAction(tvPipMenuView$$ExternalSyntheticLambda32);
    }

    private boolean checkGravity(int i, int i2) {
        return (i & i2) == i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Path createArrowPath(int i) {
        Path path = new Path();
        path.lineTo(0.0f, i);
        float f = i / 2;
        path.lineTo(f, f);
        path.close();
        return path;
    }

    private void hideAllUserControls() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2923403210640211902L, 0L, TAG);
        }
        if (this.mCurrentMenuMode == 0) {
            return;
        }
        setMenuButtonsVisible(false);
        hideMovementHints();
        setFrameHighlighted(false);
        animateAlphaTo(0.0f, this.mDimLayer);
    }

    private void initArrow(View view, ViewOutlineProvider viewOutlineProvider, Drawable drawable, int i) {
        view.setOutlineProvider(viewOutlineProvider);
        view.setBackground(drawable);
        view.setRotation(i);
        view.setElevation(this.mArrowElevation);
    }

    private void initMoveArrows() throws Resources.NotFoundException {
        int dimensionPixelSize = ((FrameLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.pip_menu_arrow_size);
        Path pathCreateArrowPath = createArrowPath(dimensionPixelSize);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        float f = dimensionPixelSize;
        shapeDrawable.setShape(new PathShape(pathCreateArrowPath, f, f));
        shapeDrawable.setTint(((FrameLayout) this).mContext.getResources().getColor(R.color.tv_pip_menu_arrow_color));
        ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: com.android.wm.shell.pip.tv.TvPipMenuView.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setPath(TvPipMenuView.this.createArrowPath(view.getMeasuredHeight()));
            }
        };
        initArrow(this.mArrowRight, viewOutlineProvider, shapeDrawable, 0);
        initArrow(this.mArrowDown, viewOutlineProvider, shapeDrawable, 90);
        initArrow(this.mArrowLeft, viewOutlineProvider, shapeDrawable, 180);
        initArrow(this.mArrowUp, viewOutlineProvider, shapeDrawable, 270);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$animateAlphaTo$1(float f, View view) {
        if (f != 0.0f) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$animateAlphaTo$2(float f, View view) {
        if (f == 0.0f) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scrollToFirstAction$0() {
        refocusButton(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setArrowA11yEnabled$4(int i, View view) {
        this.mListener.onPipMovement(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showMovementHints$3(View view) {
        this.mListener.onExitCurrentMenuMode();
    }

    private boolean refocusButton(int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 9118271362445949654L, 4L, TAG, Long.valueOf(i));
        }
        View viewFindViewByPosition = this.mButtonLayoutManager.findViewByPosition(i);
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
            viewFindViewByPosition.requestAccessibilityFocus();
        }
        return viewFindViewByPosition != null;
    }

    private void scrollToFirstAction() {
        View focusedChild = this.mActionButtonsRecyclerView.getFocusedChild();
        if (focusedChild != null) {
            focusedChild.clearFocus();
        }
        this.mButtonLayoutManager.scrollToPosition(0);
        RecyclerView recyclerView = this.mActionButtonsRecyclerView;
        TvPipMenuView$$ExternalSyntheticLambda1 tvPipMenuView$$ExternalSyntheticLambda1 = new TvPipMenuView$$ExternalSyntheticLambda1();
        tvPipMenuView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        recyclerView.post(tvPipMenuView$$ExternalSyntheticLambda1);
    }

    private void setArrowA11yEnabled(View view, boolean z, int i) {
        view.setClickable(z);
        if (z) {
            TvPipMenuView$$ExternalSyntheticLambda0 tvPipMenuView$$ExternalSyntheticLambda0 = new TvPipMenuView$$ExternalSyntheticLambda0();
            tvPipMenuView$$ExternalSyntheticLambda0.f$0 = this;
            tvPipMenuView$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            view.setOnClickListener(tvPipMenuView$$ExternalSyntheticLambda0);
        }
    }

    private void setButtonPadding(boolean z) {
        RecyclerView recyclerView = this.mActionButtonsRecyclerView;
        if (z) {
            int i = this.mButtonStartEndOffset;
            recyclerView.setPadding(0, i, 0, i);
        } else {
            int i2 = this.mButtonStartEndOffset;
            recyclerView.setPadding(i2, 0, i2, 0);
        }
    }

    private void setFrameHighlighted(boolean z) {
        this.mMenuFrameView.setActivated(z);
    }

    private void setMenuButtonsVisible(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8201885995407323840L, 12L, TAG, Boolean.valueOf(z));
        }
        animateAlphaTo(z ? 1.0f : 0.0f, this.mActionButtonsRecyclerView);
    }

    private void showAllActionsMenu() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8402883812567104803L, 0L, TAG);
        }
        if (this.mCurrentMenuMode == 2) {
            return;
        }
        setMenuButtonsVisible(true);
        hideMovementHints();
        setFrameHighlighted(true);
        animateAlphaTo(1.0f, this.mDimLayer);
        this.mEduTextDrawer.closeIfNeeded();
        if (this.mCurrentMenuMode == 1) {
            refocusButton(this.mTvPipActionsProvider.getFirstIndexOfAction(2));
        }
    }

    private void showMoveMenu() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7446259584377735766L, 0L, TAG);
        }
        if (this.mCurrentMenuMode == 1) {
            return;
        }
        showMovementHints();
        setMenuButtonsVisible(false);
        setFrameHighlighted(true);
        animateAlphaTo(this.mA11yManager.isEnabled() ? 1.0f : 0.0f, this.mDimLayer);
        this.mEduTextDrawer.closeIfNeeded();
    }

    private void updatePipFrameBounds() {
        ViewGroup.LayoutParams layoutParams;
        if (this.mPipFrameView.getVisibility() == 0 && (layoutParams = this.mPipFrameView.getLayoutParams()) != null) {
            layoutParams.width = (this.mPipMenuBorderWidth * 2) + this.mCurrentPipBounds.width();
            layoutParams.height = (this.mPipMenuBorderWidth * 2) + this.mCurrentPipBounds.height();
            this.mPipFrameView.setLayoutParams(layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = this.mPipView.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = this.mCurrentPipBounds.width();
            layoutParams2.height = this.mCurrentPipBounds.height();
            this.mPipView.setLayoutParams(layoutParams2);
        }
        View focusedChild = this.mActionButtonsRecyclerView.getFocusedChild();
        if (focusedChild != null) {
            RecyclerView recyclerView = this.mActionButtonsRecyclerView;
            recyclerView.scrollToPosition(recyclerView.getChildLayoutPosition(focusedChild));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchKeyEvent(android.view.KeyEvent r4) {
        /*
            r3 = this;
            int r0 = r4.getAction()
            r1 = 1
            if (r0 != r1) goto L52
            int r0 = r4.getKeyCode()
            r2 = 4
            if (r0 != r2) goto L14
            com.android.wm.shell.pip.tv.TvPipMenuView$Listener r3 = r3.mListener
            r3.onExitCurrentMenuMode()
            return r1
        L14:
            int r0 = r4.getKeyCode()
            r2 = 66
            if (r0 == r2) goto L3b
            switch(r0) {
                case 19: goto L20;
                case 20: goto L20;
                case 21: goto L20;
                case 22: goto L20;
                case 23: goto L3b;
                default: goto L1f;
            }
        L1f:
            goto L52
        L20:
            com.android.wm.shell.pip.tv.TvPipMenuView$Listener r0 = r3.mListener
            r0.onUserInteracting()
            int r0 = r3.mCurrentMenuMode
            if (r0 != r1) goto L52
            android.view.accessibility.AccessibilityManager r0 = r3.mA11yManager
            boolean r0 = r0.isEnabled()
            if (r0 != 0) goto L52
            com.android.wm.shell.pip.tv.TvPipMenuView$Listener r3 = r3.mListener
            int r4 = r4.getKeyCode()
            r3.onPipMovement(r4)
            return r1
        L3b:
            com.android.wm.shell.pip.tv.TvPipMenuView$Listener r0 = r3.mListener
            r0.onUserInteracting()
            int r0 = r3.mCurrentMenuMode
            if (r0 != r1) goto L52
            android.view.accessibility.AccessibilityManager r0 = r3.mA11yManager
            boolean r0 = r0.isEnabled()
            if (r0 != 0) goto L52
            com.android.wm.shell.pip.tv.TvPipMenuView$Listener r3 = r3.mListener
            r3.onExitCurrentMenuMode()
            return r1
        L52:
            boolean r3 = super.dispatchKeyEvent(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.pip.tv.TvPipMenuView.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public Rect getPipMenuContainerBounds(Rect rect) {
        Rect rect2 = new Rect(rect);
        int i = this.mPipMenuOuterSpace;
        rect2.inset(-i, -i);
        rect2.bottom += this.mEduTextDrawer.getEduTextDrawerHeight();
        return rect2;
    }

    public void hideMovementHints() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -244261231739588154L, 0L, TAG);
        }
        if (this.mCurrentMenuMode != 1) {
            return;
        }
        animateAlphaTo(0.0f, this.mArrowUp);
        animateAlphaTo(0.0f, this.mArrowRight);
        animateAlphaTo(0.0f, this.mArrowDown);
        animateAlphaTo(0.0f, this.mArrowLeft);
        animateAlphaTo(0.0f, this.mA11yDoneButton);
    }

    @Override // com.android.wm.shell.pip.tv.TvPipActionsProvider.Listener
    public void onActionsChanged(int i, int i2, int i3) {
        this.mRecyclerViewAdapter.notifyItemRangeChanged(i3, i2);
        if (i > 0) {
            this.mRecyclerViewAdapter.notifyItemRangeInserted(i3 + i2, i);
        } else if (i < 0) {
            this.mRecyclerViewAdapter.notifyItemRangeRemoved(i3 + i2, -i);
        }
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuEduTextDrawer.Listener
    public void onCloseEduTextAnimationEnd() {
        this.mListener.onCloseEduTextMenuBoundsChange();
        this.mEduTextDrawer.setVisibility(8);
        this.mPipFrameView.setVisibility(8);
        this.mEduTextContainer.setVisibility(8);
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuEduTextDrawer.Listener
    public void onCloseEduTextAnimationStart() {
        this.mListener.onCloseEduText();
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuEduTextDrawer.Listener
    public void onCloseEduTextAnimationUpdate() {
        this.mListener.onCloseEduTextMenuBoundsChange();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public void onPipTransitionFinished(boolean z) throws Resources.NotFoundException {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -9013260277805139273L, 0L, TAG);
        }
        ViewPropertyAnimator duration = this.mPipBackground.animate().alpha(0.0f).setDuration(this.mResizeAnimationDuration / 2);
        Interpolator interpolator = TvPipInterpolators.ENTER;
        duration.setInterpolator(interpolator).start();
        if (z) {
            this.mEduTextDrawer.init();
        }
        ?? r1 = this.mCurrentPipBounds.height() <= this.mCurrentPipBounds.width() ? 0 : 1;
        this.mButtonLayoutManager.setOrientation((int) r1);
        setButtonPadding(r1);
        if (this.mCurrentMenuMode != 2 || this.mActionButtonsRecyclerView.getAlpha() == 1.0f) {
            return;
        }
        this.mActionButtonsRecyclerView.animate().alpha(1.0f).setInterpolator(interpolator).setDuration(this.mResizeAnimationDuration / 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    public void onPipTransitionToTargetBoundsStarted(Rect rect) {
        if (rect == null) {
            return;
        }
        if (this.mCurrentPipBounds != null && PipUtils.aspectRatioChanged(r0.width() / this.mCurrentPipBounds.height(), rect.width() / rect.height())) {
            this.mPipBackground.animate().alpha(1.0f).setInterpolator(TvPipInterpolators.EXIT).setDuration(this.mResizeAnimationDuration / 2).start();
        }
        ?? r10 = rect.height() > rect.width() ? 1 : 0;
        boolean z = r10 != (this.mButtonLayoutManager.getOrientation() == 1);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -255422319169160282L, 12L, TAG, Boolean.valueOf(z));
        }
        if (z) {
            if (this.mCurrentMenuMode == 2) {
                this.mActionButtonsRecyclerView.animate().alpha(0.0f).setInterpolator(TvPipInterpolators.EXIT).setDuration(this.mResizeAnimationDuration / 2);
            } else {
                this.mButtonLayoutManager.setOrientation((int) r10);
                setButtonPadding(r10);
            }
        }
    }

    public void resetMenu() {
        scrollToFirstAction();
    }

    public void setPipBounds(Rect rect) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 716960109849034538L, 20L, TAG, Long.valueOf(rect.width()), Long.valueOf(rect.height()));
        }
        if (rect.equals(this.mCurrentPipBounds)) {
            return;
        }
        this.mCurrentPipBounds.set(rect);
        updatePipFrameBounds();
    }

    public void setPipGravity(int i) {
        this.mCurrentPipGravity = i;
        if (this.mCurrentMenuMode == 1) {
            showMovementHints();
        }
    }

    public void showMovementHints() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3165586110089346911L, 0L, TAG, String.valueOf(Gravity.toString(this.mCurrentPipGravity)));
        }
        animateAlphaTo(checkGravity(this.mCurrentPipGravity, 80) ? 1.0f : 0.0f, this.mArrowUp);
        animateAlphaTo(checkGravity(this.mCurrentPipGravity, 48) ? 1.0f : 0.0f, this.mArrowDown);
        animateAlphaTo(checkGravity(this.mCurrentPipGravity, 5) ? 1.0f : 0.0f, this.mArrowLeft);
        animateAlphaTo(checkGravity(this.mCurrentPipGravity, 3) ? 1.0f : 0.0f, this.mArrowRight);
        boolean zIsEnabled = this.mA11yManager.isEnabled();
        setArrowA11yEnabled(this.mArrowUp, zIsEnabled, 19);
        setArrowA11yEnabled(this.mArrowDown, zIsEnabled, 20);
        setArrowA11yEnabled(this.mArrowLeft, zIsEnabled, 21);
        setArrowA11yEnabled(this.mArrowRight, zIsEnabled, 22);
        animateAlphaTo(zIsEnabled ? 1.0f : 0.0f, this.mA11yDoneButton);
        if (zIsEnabled) {
            this.mA11yDoneButton.setVisibility(0);
            TvWindowMenuActionButton tvWindowMenuActionButton = this.mA11yDoneButton;
            TvPipMenuView$$ExternalSyntheticLambda2 tvPipMenuView$$ExternalSyntheticLambda2 = new TvPipMenuView$$ExternalSyntheticLambda2();
            tvPipMenuView$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            tvWindowMenuActionButton.setOnClickListener(tvPipMenuView$$ExternalSyntheticLambda2);
            this.mA11yDoneButton.requestFocus();
            this.mA11yDoneButton.requestAccessibilityFocus();
        }
    }

    public void transitionToMenuMode(int i) {
        if (i == 0) {
            hideAllUserControls();
        } else if (i == 1) {
            showMoveMenu();
        } else {
            if (i != 2) {
                Regex$$ExternalSyntheticBUOutline0.m(TvPipMenuController.getMenuModeString(this.mCurrentMenuMode), "Unknown TV PiP menu mode: ");
                return;
            }
            showAllActionsMenu();
        }
        this.mCurrentMenuMode = i;
    }
}
