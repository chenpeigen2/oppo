package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.keyguard.fpquicklaunch.quicklaunch.view.QuickLaunchRoundIcon;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.QuickLaunchStatistic;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.FpQLMoldelWriter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.IReinitializeCallback;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchData;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchItem;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.AnimatorHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.EditViewAnimateStrategy;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.strategy.ItemsAnimateStrategy;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchBaseContainer;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.DataStorageHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.GraphicsUtils;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class QuickLaunchBaseContainer extends FrameLayout implements IReinitializeCallback {
    public static final Companion Companion = new Companion();
    public static final String TAG = "QuickLaunchContainer";
    public float angleSection;
    private ArrayList<Animator> animatorsCache;
    public boolean canSelected;
    private QuickLaunchEditView editView;
    private final EditViewAnimateStrategy editViewAnimate;
    public int eventX;
    public int eventY;
    private final Region fastRegion;
    private Drawable gaussDrawable;
    private EffectiveAnimationView gestureAnimView;
    public boolean isAllAppEmpty;
    public boolean isFastGlided;
    private ArrayList<QuickLaunchItem> itemList;
    private final ItemsAnimateStrategy itemsAnimate;
    private final Lazy keyguardStateController$delegate;
    private QuickLaunchTextView labelTextView;
    public int lastIndex;
    public int lastMessageState;
    private final Lazy launcherApps$delegate;
    private final Lazy mFpQLMoldelWriter$delegate;
    private final Lazy mainHandler$delegate;
    private QuickLaunchTextView nameTextView;
    private final Lazy packageManager$delegate;
    private Paint paint;
    private QuickLaunchRoundIcon roundIcon;
    private LinearLayout textLayout;
    public boolean touchDownOrMove;
    public boolean touchUp;
    private final Handler uihandler;
    private final Lazy updateMonitor$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public QuickLaunchBaseContainer(Context context, QuickLaunchManager quickLaunchManager, Handler handler) {
        super(context);
        this.uihandler = handler;
        final int i = 0;
        QuickLaunchBaseContainer$$ExternalSyntheticLambda0 quickLaunchBaseContainer$$ExternalSyntheticLambda0 = new QuickLaunchBaseContainer$$ExternalSyntheticLambda0(0);
        quickLaunchBaseContainer$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this.packageManager$delegate = LazyKt__LazyJVMKt.lazy(quickLaunchBaseContainer$$ExternalSyntheticLambda0);
        this.mainHandler$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchBaseContainer$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        QuickLaunchBaseContainer.Companion companion = QuickLaunchBaseContainer.Companion;
                        return new Handler(Looper.getMainLooper());
                    case 1:
                        QuickLaunchBaseContainer.Companion companion2 = QuickLaunchBaseContainer.Companion;
                        return (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
                    default:
                        QuickLaunchBaseContainer.Companion companion3 = QuickLaunchBaseContainer.Companion;
                        return (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
                }
            }
        });
        final int i2 = 1;
        QuickLaunchBaseContainer$$ExternalSyntheticLambda0 quickLaunchBaseContainer$$ExternalSyntheticLambda02 = new QuickLaunchBaseContainer$$ExternalSyntheticLambda0(1);
        quickLaunchBaseContainer$$ExternalSyntheticLambda02.f$0 = context;
        VarHandle.storeStoreFence();
        this.launcherApps$delegate = LazyKt__LazyJVMKt.lazy(quickLaunchBaseContainer$$ExternalSyntheticLambda02);
        this.itemList = new ArrayList<>();
        this.lastIndex = -1;
        this.fastRegion = new Region();
        this.updateMonitor$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchBaseContainer$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        QuickLaunchBaseContainer.Companion companion = QuickLaunchBaseContainer.Companion;
                        return new Handler(Looper.getMainLooper());
                    case 1:
                        QuickLaunchBaseContainer.Companion companion2 = QuickLaunchBaseContainer.Companion;
                        return (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
                    default:
                        QuickLaunchBaseContainer.Companion companion3 = QuickLaunchBaseContainer.Companion;
                        return (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
                }
            }
        });
        final int i3 = 2;
        this.keyguardStateController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchBaseContainer$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        QuickLaunchBaseContainer.Companion companion = QuickLaunchBaseContainer.Companion;
                        return new Handler(Looper.getMainLooper());
                    case 1:
                        QuickLaunchBaseContainer.Companion companion2 = QuickLaunchBaseContainer.Companion;
                        return (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
                    default:
                        QuickLaunchBaseContainer.Companion companion3 = QuickLaunchBaseContainer.Companion;
                        return (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
                }
            }
        });
        this.animatorsCache = new ArrayList<>();
        this.lastMessageState = -1;
        this.itemsAnimate = new ItemsAnimateStrategy();
        this.editViewAnimate = new EditViewAnimateStrategy();
        QuickLaunchBaseContainer$$ExternalSyntheticLambda0 quickLaunchBaseContainer$$ExternalSyntheticLambda03 = new QuickLaunchBaseContainer$$ExternalSyntheticLambda0(2);
        quickLaunchBaseContainer$$ExternalSyntheticLambda03.f$0 = context;
        VarHandle.storeStoreFence();
        this.mFpQLMoldelWriter$delegate = LazyKt__LazyJVMKt.lazy(quickLaunchBaseContainer$$ExternalSyntheticLambda03);
        Paint paint = new Paint(1);
        this.paint = paint;
        paint.setColor(-65536);
        this.roundIcon = new QuickLaunchRoundIcon(context, quickLaunchManager);
        quickLaunchManager.addReinitializeCallback(this);
        initItems();
        initGestureAnim();
        initTextView();
    }

    private final LauncherApps getLauncherApps() {
        return (LauncherApps) this.launcherApps$delegate.getValue();
    }

    private final FpQLMoldelWriter getMFpQLMoldelWriter() {
        return (FpQLMoldelWriter) this.mFpQLMoldelWriter$delegate.getValue();
    }

    public final void addViewIfNotContains(View view) {
        if (view == null || indexOfChild(view) != -1) {
            return;
        }
        addView(view);
    }

    public final boolean getCanSelected() {
        return this.canSelected;
    }

    public final float getDimensionInSpDef(Resources resources, int i) {
        float f = resources.getDisplayMetrics().density;
        return (Float.isNaN(f) || f <= 0.0f || Float.isInfinite(f)) ? resources.getDimension(i) / 1.0f : resources.getDimension(i) / f;
    }

    public final int getEventX() {
        return this.eventX;
    }

    public final int getEventY() {
        return this.eventY;
    }

    public final Region getFastRegion() {
        return this.fastRegion;
    }

    public final ArrayList<QuickLaunchItem> getItemList() {
        return this.itemList;
    }

    public final KeyguardStateController getKeyguardStateController() {
        return (KeyguardStateController) this.keyguardStateController$delegate.getValue();
    }

    public final int getLastIndex() {
        return this.lastIndex;
    }

    public final Handler getMainHandler() {
        return (Handler) this.mainHandler$delegate.getValue();
    }

    public final PackageManager getPackageManager() {
        return (PackageManager) this.packageManager$delegate.getValue();
    }

    public final Paint getPaint() {
        return this.paint;
    }

    public final QuickLaunchRoundIcon getRoundIcon() {
        return this.roundIcon;
    }

    public final boolean getTouchDownOrMove() {
        return this.touchDownOrMove;
    }

    public final boolean getTouchUp() {
        return this.touchUp;
    }

    public final Handler getUihandler() {
        return this.uihandler;
    }

    public final KeyguardUpdateMonitor getUpdateMonitor() {
        return (KeyguardUpdateMonitor) this.updateMonitor$delegate.getValue();
    }

    public final void initGestureAnim() {
        DataStorageHelper.Companion.getInstance(getContext()).getClass();
        EffectiveAnimationView effectiveAnimationView = this.gestureAnimView;
        if (effectiveAnimationView != null && effectiveAnimationView.effectiveDrawable.isAnimating()) {
            EffectiveAnimationView effectiveAnimationView2 = this.gestureAnimView;
            effectiveAnimationView2.getClass();
            effectiveAnimationView2.cancelAnimation();
        }
        EffectiveAnimationView effectiveAnimationView3 = this.gestureAnimView;
        if (effectiveAnimationView3 != null && indexOfChild(effectiveAnimationView3) != -1) {
            removeView(effectiveAnimationView3);
        }
        EffectiveAnimationView effectiveAnimationView4 = new EffectiveAnimationView(getContext());
        this.gestureAnimView = effectiveAnimationView4;
        effectiveAnimationView4.setImageAssetsFolder(File.separator);
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, 1.0f);
        EffectiveAnimationView effectiveAnimationView5 = this.gestureAnimView;
        effectiveAnimationView5.getClass();
        effectiveAnimationView5.setImageMatrix(matrix);
        EffectiveAnimationView effectiveAnimationView6 = this.gestureAnimView;
        effectiveAnimationView6.getClass();
        effectiveAnimationView6.setRepeatMode(1);
        EffectiveAnimationView effectiveAnimationView7 = this.gestureAnimView;
        effectiveAnimationView7.getClass();
        effectiveAnimationView7.setRepeatCount(1);
        EffectiveAnimationView effectiveAnimationView8 = this.gestureAnimView;
        effectiveAnimationView8.getClass();
        effectiveAnimationView8.setAnimation(QuickLaunchData.KGD_QUICK_LAUNCH_GESTURE_ANIMATION_JSON);
        QuickLaunchData quickLaunchData = QuickLaunchData.INSTANCE;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(quickLaunchData.getGestureViewWidth(), quickLaunchData.getGestureViewHeight(), 81);
        layoutParams.bottomMargin = ((quickLaunchData.getIconSize() / 2) + quickLaunchData.getIconMarginBottom()) - (quickLaunchData.getImageLayoutSize() / 2);
        EffectiveAnimationView effectiveAnimationView9 = this.gestureAnimView;
        effectiveAnimationView9.getClass();
        effectiveAnimationView9.setLayoutParams(layoutParams);
        EffectiveAnimationView effectiveAnimationView10 = this.gestureAnimView;
        effectiveAnimationView10.getClass();
        effectiveAnimationView10.setVisibility(8);
    }

    public final void initItems() {
        int i;
        char c;
        QuickLaunchData quickLaunchData = QuickLaunchData.INSTANCE;
        this.angleSection = quickLaunchData.getMaxAngle();
        float maxAngle = quickLaunchData.getMaxAngle();
        if (quickLaunchData.getMaxItems() > 1) {
            this.angleSection = quickLaunchData.getMaxAngle() / (quickLaunchData.getMaxItems() - 1);
            maxAngle = quickLaunchData.getMaxAngle() / quickLaunchData.getMaxItems();
        }
        if (this.angleSection > 90.0f) {
            this.angleSection = 90.0f;
        }
        if (maxAngle > 90.0f) {
            maxAngle = 90.0f;
        }
        char c2 = 2;
        float f = quickLaunchData.getMaxItems() != 2 ? maxAngle : 90.0f;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("initItems - angleSection=", this.angleSection, "QuickLaunchContainer-->", "SystemUi--Keyguard");
        }
        ScreenResolutionHelper.Companion companion = ScreenResolutionHelper.Companion;
        int baseDisplayWidth = companion.getInstance(((FrameLayout) this).mContext).getBaseDisplayWidth();
        int baseDisplayHeight = companion.getInstance(((FrameLayout) this).mContext).getBaseDisplayHeight();
        int i2 = baseDisplayWidth / 2;
        Point point = new Point(i2, (baseDisplayHeight - quickLaunchData.getIconMarginBottom()) - (quickLaunchData.getIconSize() / 2));
        double degrees = Math.toDegrees(Math.atan2(baseDisplayWidth, i2));
        double d = 180.0d - degrees;
        int i3 = point.y + 120;
        Path path = new Path();
        path.addCircle(point.x, point.y, 200.0f, Path.Direction.CCW);
        ArrayList<QuickLaunchItem> arrayList = this.itemList;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            QuickLaunchItem quickLaunchItem = arrayList.get(i4);
            i4++;
            FrameLayout imageLayout = quickLaunchItem.getImageLayout();
            if (imageLayout != null) {
                c = c2;
                if (indexOfChild(imageLayout) != -1) {
                    removeView(imageLayout);
                }
            } else {
                c = c2;
            }
            c2 = c;
        }
        this.itemList.clear();
        int maxItems = QuickLaunchData.INSTANCE.getMaxItems();
        int i5 = i3;
        float f2 = f;
        int i6 = 0;
        int i7 = 0;
        while (i6 < maxItems) {
            QuickLaunchItem quickLaunchItem2 = new QuickLaunchItem();
            quickLaunchItem2.setTag(i6);
            int i8 = i6;
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(R.layout.kgd_fp_ql_image_layout, (ViewGroup) this, false);
            QuickLaunchData quickLaunchData2 = QuickLaunchData.INSTANCE;
            float f3 = f;
            int i9 = maxItems;
            int i10 = i7;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(quickLaunchData2.getImageLayoutSize(), quickLaunchData2.getImageLayoutSize(), 81);
            layoutParams.bottomMargin = ((quickLaunchData2.getIconSize() / 2) + quickLaunchData2.getIconMarginBottom()) - (quickLaunchData2.getImageLayoutSize() / 2);
            frameLayout.setLayoutParams(layoutParams);
            frameLayout.setVisibility(8);
            quickLaunchItem2.setImageLayout(frameLayout);
            ImageView imageView = (ImageView) frameLayout.findViewById(R.id.image_item);
            if (imageView != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams2.width = quickLaunchData2.getImageSize();
                layoutParams2.height = quickLaunchData2.getImageSize();
                imageView.setLayoutParams(layoutParams2);
                imageView.setVisibility(0);
                quickLaunchItem2.setMainImageView(imageView);
            }
            ImageView imageView2 = (ImageView) frameLayout.findViewById(R.id.image_app);
            if (imageView2 != null) {
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) imageView2.getLayoutParams();
                layoutParams3.width = quickLaunchData2.getSecondImageSize();
                layoutParams3.height = quickLaunchData2.getSecondImageSize();
                imageView2.setLayoutParams(layoutParams3);
                i = 0;
                imageView2.setVisibility(0);
                quickLaunchItem2.setSecondImageView(imageView2);
            } else {
                i = 0;
            }
            Point point2 = new Point();
            GraphicsUtils graphicsUtils = GraphicsUtils.INSTANCE;
            Path pathCreateArcPath = graphicsUtils.createArcPath(((FrameLayout) this).mContext, new Point(point.x, point.y + 120), f2, degrees, d, i10, i5, point2);
            pathCreateArcPath.op(path, Path.Op.DIFFERENCE);
            Region regionCreateArcRegion = graphicsUtils.createArcRegion(pathCreateArcPath, new Region(i, i, baseDisplayWidth, baseDisplayHeight));
            quickLaunchItem2.setPath(pathCreateArcPath);
            quickLaunchItem2.setValidRegion(regionCreateArcRegion);
            this.itemList.add(quickLaunchItem2);
            f2 += f3;
            i7 = point2.x;
            i6 = i8 + 1;
            i5 = point2.y;
            f = f3;
            maxItems = i9;
        }
        this.fastRegion.setPath(path, new Region(0, 0, baseDisplayWidth, baseDisplayHeight));
    }

    public final void initTextView() {
        LinearLayout linearLayout = this.textLayout;
        if (linearLayout != null && indexOfChild(linearLayout) != -1) {
            removeView(linearLayout);
        }
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.textLayout = linearLayout2;
        linearLayout2.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 81);
        QuickLaunchData quickLaunchData = QuickLaunchData.INSTANCE;
        layoutParams.bottomMargin = quickLaunchData.getLabelTextMarginBottom();
        LinearLayout linearLayout3 = this.textLayout;
        linearLayout3.getClass();
        linearLayout3.setLayoutParams(layoutParams);
        this.nameTextView = new QuickLaunchTextView(getContext());
        this.labelTextView = new QuickLaunchTextView(getContext());
        setTextSize();
        QuickLaunchTextView quickLaunchTextView = this.nameTextView;
        quickLaunchTextView.getClass();
        quickLaunchTextView.setAlpha(0.55f);
        LinearLayout linearLayout4 = this.textLayout;
        linearLayout4.getClass();
        linearLayout4.addView(this.nameTextView);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = quickLaunchData.getLabelTextMarginTop();
        QuickLaunchTextView quickLaunchTextView2 = this.labelTextView;
        quickLaunchTextView2.getClass();
        quickLaunchTextView2.setLayoutParams(layoutParams2);
        QuickLaunchTextView quickLaunchTextView3 = this.labelTextView;
        quickLaunchTextView3.getClass();
        quickLaunchTextView3.setAlpha(0.3f);
        LinearLayout linearLayout5 = this.textLayout;
        linearLayout5.getClass();
        linearLayout5.addView(this.labelTextView);
    }

    public final void motionBlur(int i) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        ViewRootImpl viewRootImpl = getViewRootImpl();
        SurfaceControl surfaceControl = viewRootImpl != null ? viewRootImpl.getSurfaceControl() : null;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.setBackgroundBlurRadius(surfaceControl, i);
        transaction.apply();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTextSize();
        addViewIfNotContains(this.roundIcon);
        addViewIfNotContains(this.textLayout);
        addViewIfNotContains(this.gestureAnimView);
        addViewIfNotContains(this.editView);
        ArrayList<QuickLaunchItem> arrayList = this.itemList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            QuickLaunchItem quickLaunchItem = arrayList.get(i);
            i++;
            addViewIfNotContains(quickLaunchItem.getImageLayout());
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.IReinitializeCallback
    public void reinitialize(Context context) {
        initItems();
        initGestureAnim();
        initTextView();
    }

    public final boolean removeSoon() {
        return this.uihandler.hasMessages(100);
    }

    public final void reset() {
        ArrayList<QuickLaunchItem> arrayList = this.itemList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            QuickLaunchItem quickLaunchItem = arrayList.get(i);
            i++;
            QuickLaunchItem quickLaunchItem2 = quickLaunchItem;
            FrameLayout imageLayout = quickLaunchItem2.getImageLayout();
            if (imageLayout != null) {
                imageLayout.setVisibility(8);
            }
            ImageView mainImageView = quickLaunchItem2.getMainImageView();
            mainImageView.getClass();
            mainImageView.setImageDrawable(null);
            ImageView secondImageView = quickLaunchItem2.getSecondImageView();
            secondImageView.getClass();
            secondImageView.setImageDrawable(null);
        }
        setBackgroundColor(0);
        QuickLaunchEditView quickLaunchEditView = this.editView;
        if (quickLaunchEditView != null) {
            ImageView circleView = quickLaunchEditView.getCircleView();
            if (circleView != null) {
                circleView.setAlpha(0.0f);
                circleView.setScaleX(0.0f);
                circleView.setScaleY(0.0f);
            }
            ImageView iconView = quickLaunchEditView.getIconView();
            if (iconView != null) {
                iconView.setAlpha(0.0f);
                iconView.setScaleX(0.0f);
                iconView.setScaleY(0.0f);
            }
        }
        motionBlur(0);
        QuickLaunchRoundIcon quickLaunchRoundIcon = this.roundIcon;
        if (quickLaunchRoundIcon != null) {
            quickLaunchRoundIcon.setImageDrawable(null);
        }
        this.gaussDrawable = null;
        this.isAllAppEmpty = false;
        this.isFastGlided = false;
        stopGestureAnim();
    }

    public final void setAllAppEmpty(boolean z) {
        this.isAllAppEmpty = z;
    }

    public final void setCanSelected(boolean z) {
        this.canSelected = z;
    }

    public final void setEventX(int i) {
        this.eventX = i;
    }

    public final void setEventY(int i) {
        this.eventY = i;
    }

    public final void setFastGlided(boolean z) {
        this.isFastGlided = z;
    }

    public final void setFinishedQuickLaunch(boolean z) {
    }

    public final void setItemList(ArrayList<QuickLaunchItem> arrayList) {
        this.itemList = arrayList;
    }

    public final void setLastIndex(int i) {
        this.lastIndex = i;
    }

    public final void setPaint(Paint paint) {
        this.paint = paint;
    }

    public final void setRoundIcon(QuickLaunchRoundIcon quickLaunchRoundIcon) {
        this.roundIcon = quickLaunchRoundIcon;
    }

    public final void setTextSize() {
        Context contextUpdateDisplayConfiguration$default = KeyguardUtils.Companion.updateDisplayConfiguration$default(KeyguardUtils.Companion, getContext(), false, 6);
        Resources resources = contextUpdateDisplayConfiguration$default != null ? contextUpdateDisplayConfiguration$default.getResources() : null;
        if (resources != null) {
            float dimensionInSpDef = getDimensionInSpDef(resources, R.dimen.kgd_fp_ql_app_or_shortcuts_name_text_size);
            float dimensionInSpDef2 = getDimensionInSpDef(resources, R.dimen.kgd_fp_ql_shortcuts_label_text_size);
            QuickLaunchTextView quickLaunchTextView = this.nameTextView;
            if (quickLaunchTextView != null) {
                quickLaunchTextView.setTextSize(2, dimensionInSpDef);
            }
            QuickLaunchTextView quickLaunchTextView2 = this.labelTextView;
            if (quickLaunchTextView2 != null) {
                quickLaunchTextView2.setTextSize(2, dimensionInSpDef2);
            }
        }
    }

    public final void setTouchDownOrMove(boolean z) {
        this.touchDownOrMove = z;
    }

    public final void setTouchUp(boolean z) {
        this.touchUp = z;
    }

    public final void startLongPressAnim$1() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("startLongPressAnim isFastGlided=", "QuickLaunchContainer-->", "SystemUi--Keyguard", this.isFastGlided);
        }
        int i = 0;
        if (this.isFastGlided) {
            this.isFastGlided = false;
            if (this.touchDownOrMove) {
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVibratorHelper().vibrateShort(49);
                triggerQuickLaunch();
                return;
            }
            return;
        }
        QuickLaunchRoundIcon quickLaunchRoundIcon = this.roundIcon;
        if (quickLaunchRoundIcon != null) {
            QuickLaunchBaseContainer$startLongPressAnim$2 quickLaunchBaseContainer$startLongPressAnim$2 = new QuickLaunchBaseContainer$startLongPressAnim$2();
            QuickLaunchContainer quickLaunchContainer = (QuickLaunchContainer) this;
            quickLaunchBaseContainer$startLongPressAnim$2.this$0 = quickLaunchContainer;
            VarHandle.storeStoreFence();
            QuickLaunchBaseContainer$startLongPressAnim$3 quickLaunchBaseContainer$startLongPressAnim$3 = new QuickLaunchBaseContainer$startLongPressAnim$3(i);
            quickLaunchBaseContainer$startLongPressAnim$3.this$0 = quickLaunchContainer;
            VarHandle.storeStoreFence();
            quickLaunchRoundIcon.startLongPressAnim(quickLaunchBaseContainer$startLongPressAnim$2, quickLaunchBaseContainer$startLongPressAnim$3);
        }
    }

    public final void startLongPressRevokeAnim() {
        QuickLaunchRoundIcon quickLaunchRoundIcon = this.roundIcon;
        if (quickLaunchRoundIcon != null) {
            quickLaunchRoundIcon.startLongPressRevokeAnim();
        }
    }

    public final void startOpenActivityAnim(int i) {
        QuickLaunchEditView quickLaunchEditView;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "startOpenActivityAnim  index=", "QuickLaunchContainer-->", "SystemUi--Keyguard");
        }
        AnimatorSet gaussFadeOutAnim = AnimatorHelper.INSTANCE.getGaussFadeOutAnim(getContext());
        int i2 = 0;
        ValueAnimator valueAnimator = (ValueAnimator) gaussFadeOutAnim.getChildAnimations().get(0);
        QuickLaunchBaseContainer$startLongPressAnim$3 quickLaunchBaseContainer$startLongPressAnim$3 = new QuickLaunchBaseContainer$startLongPressAnim$3(3);
        quickLaunchBaseContainer$startLongPressAnim$3.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(quickLaunchBaseContainer$startLongPressAnim$3);
        ValueAnimator valueAnimator2 = (ValueAnimator) gaussFadeOutAnim.getChildAnimations().get(1);
        QuickLaunchBaseContainer$startLongPressAnim$3 quickLaunchBaseContainer$startLongPressAnim$32 = new QuickLaunchBaseContainer$startLongPressAnim$3(4);
        quickLaunchBaseContainer$startLongPressAnim$32.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(quickLaunchBaseContainer$startLongPressAnim$32);
        gaussFadeOutAnim.start();
        ArrayList<QuickLaunchItem> arrayList = this.itemList;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            QuickLaunchItem quickLaunchItem = arrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            FrameLayout imageLayout = quickLaunchItem.getImageLayout();
            imageLayout.getClass();
            if (i2 == i) {
                this.itemsAnimate.animateAfterChosen(imageLayout);
            } else if (i != -1) {
                this.itemsAnimate.animateAfterOtherChosen(imageLayout);
            }
            i2 = i4;
        }
        if (i == 101 && (quickLaunchEditView = this.editView) != null) {
            this.editViewAnimate.animateAfterChosen(quickLaunchEditView);
        }
        QuickLaunchTextView quickLaunchTextView = this.nameTextView;
        if (quickLaunchTextView != null) {
            quickLaunchTextView.setText("");
        }
        QuickLaunchTextView quickLaunchTextView2 = this.labelTextView;
        if (quickLaunchTextView2 != null) {
            quickLaunchTextView2.setText("");
        }
    }

    public final void startOptionalAnim(int i) {
        if (this.lastIndex == i) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("QuickLaunchContainer-->", "SystemUi--Keyguard", KeyguardLogger$$ExternalSyntheticOutline0.m("startOptionalAnim index=", i, ", canSelected=", ", isAppEmpty=", this.canSelected), this.isAllAppEmpty);
        }
        ArrayList<QuickLaunchItem> arrayList = this.itemList;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            QuickLaunchItem quickLaunchItem = arrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            QuickLaunchItem quickLaunchItem2 = quickLaunchItem;
            FrameLayout imageLayout = quickLaunchItem2.getImageLayout();
            imageLayout.getClass();
            if (this.isAllAppEmpty) {
                ImageView mainImageView = quickLaunchItem2.getMainImageView();
                mainImageView.getClass();
                if (i == i2) {
                    mainImageView.setImageDrawable(getContext().getDrawable(R.drawable.kgd_fp_quick_launch_empty_icon_selected));
                } else if (this.lastIndex == i2) {
                    mainImageView.setImageDrawable(getContext().getDrawable(R.drawable.kgd_fp_quick_launch_empty_icon));
                }
            }
            if (i == -1 || (i >= 0 && i < 5 && this.itemList.get(i).isItemEmpty && !this.isAllAppEmpty)) {
                this.itemsAnimate.animateNormal(imageLayout);
            } else if (i == 101 || i2 != i) {
                this.itemsAnimate.animateOtherChosen(imageLayout);
            } else {
                this.itemsAnimate.animateChosen(imageLayout);
            }
            i2 = i4;
        }
        QuickLaunchEditView quickLaunchEditView = this.editView;
        if (quickLaunchEditView != null) {
            if (i == -1) {
                this.editViewAnimate.animateFadeOut(quickLaunchEditView);
            } else {
                if (i != 101) {
                    return;
                }
                this.editViewAnimate.animateChosen(quickLaunchEditView);
            }
        }
    }

    public final void startViewFadeOutAnim() {
        AnimatorSet gaussFadeOutAnim = AnimatorHelper.INSTANCE.getGaussFadeOutAnim(getContext());
        int i = 0;
        ValueAnimator valueAnimator = (ValueAnimator) gaussFadeOutAnim.getChildAnimations().get(0);
        QuickLaunchBaseContainer$startLongPressAnim$3 quickLaunchBaseContainer$startLongPressAnim$3 = new QuickLaunchBaseContainer$startLongPressAnim$3(5);
        quickLaunchBaseContainer$startLongPressAnim$3.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(quickLaunchBaseContainer$startLongPressAnim$3);
        ValueAnimator valueAnimator2 = (ValueAnimator) gaussFadeOutAnim.getChildAnimations().get(1);
        QuickLaunchBaseContainer$startLongPressAnim$3 quickLaunchBaseContainer$startLongPressAnim$32 = new QuickLaunchBaseContainer$startLongPressAnim$3(6);
        quickLaunchBaseContainer$startLongPressAnim$32.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(quickLaunchBaseContainer$startLongPressAnim$32);
        gaussFadeOutAnim.start();
        ArrayList<QuickLaunchItem> arrayList = this.itemList;
        int size = arrayList.size();
        while (i < size) {
            QuickLaunchItem quickLaunchItem = arrayList.get(i);
            i++;
            ItemsAnimateStrategy itemsAnimateStrategy = this.itemsAnimate;
            FrameLayout imageLayout = quickLaunchItem.getImageLayout();
            imageLayout.getClass();
            itemsAnimateStrategy.animateFadeOut(imageLayout);
        }
        QuickLaunchEditView quickLaunchEditView = this.editView;
        if (quickLaunchEditView != null) {
            this.editViewAnimate.animateFadeOut(quickLaunchEditView);
        }
        QuickLaunchTextView quickLaunchTextView = this.nameTextView;
        if (quickLaunchTextView != null) {
            quickLaunchTextView.setText("");
        }
        QuickLaunchTextView quickLaunchTextView2 = this.labelTextView;
        if (quickLaunchTextView2 != null) {
            quickLaunchTextView2.setText("");
        }
    }

    public final void stopAllAnimators() {
        ArrayList<Animator> arrayList = this.animatorsCache;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Animator animator = arrayList.get(i);
            i++;
            Animator animator2 = animator;
            if (animator2.isRunning()) {
                animator2.cancel();
            }
        }
        this.animatorsCache.clear();
    }

    public final void stopGestureAnim() {
        EffectiveAnimationView effectiveAnimationView = this.gestureAnimView;
        if (effectiveAnimationView != null) {
            if (effectiveAnimationView.effectiveDrawable.isAnimating()) {
                effectiveAnimationView.cancelAnimation();
            }
            if (effectiveAnimationView.getVisibility() == 0) {
                effectiveAnimationView.setVisibility(8);
            }
        }
    }

    public final void triggerQuickLaunch() {
        EffectiveAnimationView effectiveAnimationView;
        AnimatorSet gaussFadeInAnim = AnimatorHelper.INSTANCE.getGaussFadeInAnim(getContext());
        int i = 0;
        ValueAnimator valueAnimator = (ValueAnimator) gaussFadeInAnim.getChildAnimations().get(0);
        QuickLaunchBaseContainer$startLongPressAnim$3 quickLaunchBaseContainer$startLongPressAnim$3 = new QuickLaunchBaseContainer$startLongPressAnim$3(1);
        quickLaunchBaseContainer$startLongPressAnim$3.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(quickLaunchBaseContainer$startLongPressAnim$3);
        ValueAnimator valueAnimator2 = (ValueAnimator) gaussFadeInAnim.getChildAnimations().get(1);
        QuickLaunchBaseContainer$startLongPressAnim$3 quickLaunchBaseContainer$startLongPressAnim$32 = new QuickLaunchBaseContainer$startLongPressAnim$3(2);
        quickLaunchBaseContainer$startLongPressAnim$32.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(quickLaunchBaseContainer$startLongPressAnim$32);
        gaussFadeInAnim.start();
        this.animatorsCache.add(gaussFadeInAnim);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.lastIndex, "startItemEnterAnim, lastIndex=", "QuickLaunchContainer-->", "SystemUi--Keyguard");
        }
        QuickLaunchData quickLaunchData = QuickLaunchData.INSTANCE;
        float maxAngle = quickLaunchData.getMaxItems() != 1 ? quickLaunchData.getMaxItems() == 2 ? 45.0f : 90.0f - (quickLaunchData.getMaxAngle() / 2.0f) : 90.0f;
        ArrayList<QuickLaunchItem> arrayList = this.itemList;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            QuickLaunchItem quickLaunchItem = arrayList.get(i2);
            i2++;
            double d = maxAngle * 0.017453292519943295d;
            double d2 = -Math.cos(d);
            double d3 = -Math.sin(d);
            FrameLayout imageLayout = quickLaunchItem.getImageLayout();
            imageLayout.getClass();
            imageLayout.setVisibility(i);
            AnimatorHelper animatorHelper = AnimatorHelper.INSTANCE;
            QuickLaunchData quickLaunchData2 = QuickLaunchData.INSTANCE;
            float f = maxAngle;
            animatorHelper.getItemTranslationAnim(imageLayout, (float) (quickLaunchData2.getMoveStart() * d2), (float) (d2 * quickLaunchData2.getMoveEnd()), (float) (quickLaunchData2.getMoveStart() * d3), (float) (d3 * quickLaunchData2.getMoveEnd())).start();
            if (this.lastIndex == -1) {
                this.itemsAnimate.animateFadeIn(imageLayout);
            }
            maxAngle = f + this.angleSection;
            i = 0;
        }
        this.canSelected = true;
        if (!this.isAllAppEmpty) {
            updateMessage(100);
        }
        updateMessage(this.lastIndex);
        if (this.isAllAppEmpty && (effectiveAnimationView = this.gestureAnimView) != null) {
            QuickLaunchBaseContainer$startGestureAnim$1$1 quickLaunchBaseContainer$startGestureAnim$1$1 = new QuickLaunchBaseContainer$startGestureAnim$1$1();
            quickLaunchBaseContainer$startGestureAnim$1$1.this$0 = this;
            quickLaunchBaseContainer$startGestureAnim$1$1.$it = effectiveAnimationView;
            VarHandle.storeStoreFence();
            effectiveAnimationView.post(quickLaunchBaseContainer$startGestureAnim$1$1);
        }
        QuickLaunchStatistic.collectDataOfStartedTimes(getContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x017c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0434 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateItemsAttr() {
        /*
            Method dump skipped, instructions count: 1081
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchBaseContainer.updateItemsAttr():void");
    }

    public final void updateMessage(int i) {
        int i2 = this.lastMessageState;
        if ((i2 == 100 || i2 == 102) && i == -1 && this.canSelected) {
            return;
        }
        if (this.canSelected) {
            switch (i) {
                case 100:
                    DataStorageHelper.Companion companion = DataStorageHelper.Companion;
                    if (!companion.getInstance(getContext()).isShownGuideMessage()) {
                        companion.getInstance(getContext()).isShownDownToEditMessage();
                        QuickLaunchTextView quickLaunchTextView = this.nameTextView;
                        if (quickLaunchTextView != null) {
                            quickLaunchTextView.setText("");
                        }
                        QuickLaunchTextView quickLaunchTextView2 = this.labelTextView;
                        if (quickLaunchTextView2 != null) {
                            quickLaunchTextView2.setText("");
                            break;
                        }
                    } else {
                        QuickLaunchTextView quickLaunchTextView3 = this.nameTextView;
                        if (quickLaunchTextView3 != null) {
                            quickLaunchTextView3.setText(getContext().getString(R.string.fingerprint_ql_guide_glide_message));
                        }
                        QuickLaunchTextView quickLaunchTextView4 = this.labelTextView;
                        if (quickLaunchTextView4 != null) {
                            quickLaunchTextView4.setText("");
                            break;
                        }
                    }
                    break;
                case 101:
                    QuickLaunchTextView quickLaunchTextView5 = this.nameTextView;
                    if (quickLaunchTextView5 != null) {
                        quickLaunchTextView5.setText(getContext().getString(R.string.fingerprint_ql_edit_message));
                    }
                    QuickLaunchTextView quickLaunchTextView6 = this.labelTextView;
                    if (quickLaunchTextView6 != null) {
                        quickLaunchTextView6.setText("");
                        break;
                    }
                    break;
                case 102:
                    QuickLaunchTextView quickLaunchTextView7 = this.nameTextView;
                    if (quickLaunchTextView7 != null) {
                        quickLaunchTextView7.setText(getContext().getString(R.string.fingerprint_ql_recommend_message));
                    }
                    QuickLaunchTextView quickLaunchTextView8 = this.labelTextView;
                    if (quickLaunchTextView8 != null) {
                        quickLaunchTextView8.setText(getContext().getString(R.string.fingerprint_ql_recommend_sub_message_new));
                        break;
                    }
                    break;
                default:
                    if (!this.isAllAppEmpty) {
                        if (i != -1 && !this.itemList.get(i).isItemEmpty) {
                            String appOrShortcutsName = this.itemList.get(i).getAppOrShortcutsName();
                            String shortcutsLabel = this.itemList.get(i).getShortcutsLabel();
                            QuickLaunchTextView quickLaunchTextView9 = this.nameTextView;
                            if (quickLaunchTextView9 != null) {
                                if (TextUtils.isEmpty(appOrShortcutsName)) {
                                    appOrShortcutsName = "";
                                }
                                quickLaunchTextView9.setText(appOrShortcutsName);
                            }
                            QuickLaunchTextView quickLaunchTextView10 = this.labelTextView;
                            if (quickLaunchTextView10 != null) {
                                quickLaunchTextView10.setText(TextUtils.isEmpty(shortcutsLabel) ? "" : shortcutsLabel);
                                break;
                            }
                        } else {
                            DataStorageHelper.Companion companion2 = DataStorageHelper.Companion;
                            if (!companion2.getInstance(getContext()).isShownGuideMessage()) {
                                companion2.getInstance(getContext()).isShownDownToEditMessage();
                                QuickLaunchTextView quickLaunchTextView11 = this.nameTextView;
                                if (quickLaunchTextView11 != null) {
                                    quickLaunchTextView11.setText("");
                                }
                                QuickLaunchTextView quickLaunchTextView12 = this.labelTextView;
                                if (quickLaunchTextView12 != null) {
                                    quickLaunchTextView12.setText("");
                                    break;
                                }
                            } else {
                                QuickLaunchTextView quickLaunchTextView13 = this.nameTextView;
                                if (quickLaunchTextView13 != null) {
                                    quickLaunchTextView13.setText(getContext().getString(R.string.fingerprint_ql_guide_glide_message));
                                }
                                QuickLaunchTextView quickLaunchTextView14 = this.labelTextView;
                                if (quickLaunchTextView14 != null) {
                                    quickLaunchTextView14.setText("");
                                    break;
                                }
                            }
                        }
                    } else {
                        QuickLaunchTextView quickLaunchTextView15 = this.nameTextView;
                        if (quickLaunchTextView15 != null) {
                            quickLaunchTextView15.setText(getContext().getString(R.string.fingerprint_ql_recommend_message));
                        }
                        QuickLaunchTextView quickLaunchTextView16 = this.labelTextView;
                        if (quickLaunchTextView16 != null) {
                            quickLaunchTextView16.setText(getContext().getString(R.string.fingerprint_ql_recommend_sub_message));
                            break;
                        }
                    }
                    break;
            }
        } else {
            QuickLaunchTextView quickLaunchTextView17 = this.nameTextView;
            if (quickLaunchTextView17 != null) {
                quickLaunchTextView17.setText("");
            }
            QuickLaunchTextView quickLaunchTextView18 = this.labelTextView;
            if (quickLaunchTextView18 != null) {
                quickLaunchTextView18.setText("");
            }
        }
        this.lastMessageState = i;
    }

    public final void vibrateWhenSelected(int i) {
        if (this.lastIndex == i) {
            return;
        }
        if (i < 0 || i >= 5 || !this.itemList.get(i).isItemEmpty || this.isAllAppEmpty) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", MobileInputLogger$$ExternalSyntheticOutline0.m("vibrateWhenSelected index=", i, ", canSelected=", "QuickLaunchContainer-->", this.canSelected));
            }
            if (i == -1 || !this.canSelected) {
                return;
            }
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVibratorHelper().vibrateShort(1);
        }
    }
}
