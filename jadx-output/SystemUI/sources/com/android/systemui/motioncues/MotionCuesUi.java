package com.android.systemui.motioncues;

import android.app.motioncues.MotionCuesSettings;
import android.app.motioncues.MotionCuesVisualStyle;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.motioncues.nano.MotionBubble;
import com.android.systemui.motioncues.nano.MotionCueState;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MotionCuesUi implements ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final MotionCuesSettings DEFAULT_MOTION_CUES_SETTINGS = new MotionCuesSettings.Builder().setHorizontalSpacingDp(60).setVerticalSpacingDp(ThemeUtilsKt.OPACITY_55).setMarginSizeDp(20).setRadiusDp(15).build();
    private static final String TAG = "MotionCuesUi";
    public float bubbleGridHeight;
    public float bubbleGridWidth;
    private Drawable bubbleShape;
    public int bubbleShapeResId;
    private String clientPackageName;
    private final ConfigurationController configurationController;
    private final Context context;
    public boolean isStarted;
    public Configuration lastConfiguration;
    public int marginLeft;
    public int marginRight;
    public MotionCuesSettings motionCuesSettings;
    private OverlayView overlayView;
    public Point screenDimensions;
    public int userId;
    private final WindowManager windowManager;
    private final Paint paint = new Paint();
    private final Object lock = new Object();

    @GuardedBy({"lock"})
    private final List<MotionCue> motionCues = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class OverlayView extends View {
        public OverlayView(Context context) {
            super(context);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            MotionCuesUi.access$drawBubbles(MotionCuesUi.this, canvas);
        }
    }

    public MotionCuesUi(Context context, WindowManager windowManager, ConfigurationController configurationController) {
        this.context = context;
        this.windowManager = windowManager;
        this.configurationController = configurationController;
        reset$1();
    }

    public static final void access$drawBubbles(MotionCuesUi motionCuesUi, Canvas canvas) {
        synchronized (motionCuesUi.lock) {
            try {
                for (MotionCue motionCue : motionCuesUi.motionCues) {
                    float x = motionCue.getX();
                    float f = motionCuesUi.bubbleGridWidth;
                    float f2 = (x + f) % f;
                    float y = motionCue.getY();
                    float f3 = motionCuesUi.bubbleGridHeight;
                    float f4 = (y + f3) % f3;
                    if (f2 < 0.0f) {
                        f2 += motionCuesUi.bubbleGridWidth;
                    }
                    if (f4 < 0.0f) {
                        f4 += f3;
                    }
                    if (f2 <= motionCuesUi.marginLeft || f2 >= motionCuesUi.marginRight) {
                        float fMin = Math.min(Math.abs(motionCuesUi.marginRight - f2), Math.abs(motionCuesUi.marginLeft - f2));
                        Point point = motionCuesUi.screenDimensions;
                        MotionCuesSettings motionCuesSettings = null;
                        if (point == null) {
                            point = null;
                        }
                        float fMin2 = Math.min(fMin, Math.min(f4, point.y - f4));
                        MotionCuesSettings motionCuesSettings2 = motionCuesUi.motionCuesSettings;
                        if (motionCuesSettings2 != null) {
                            motionCuesSettings = motionCuesSettings2;
                        }
                        float radiusDp = motionCuesSettings.getRadiusDp();
                        if (fMin2 < 50.0f) {
                            radiusDp *= fMin2 / 50.0f;
                        }
                        Drawable drawable = motionCuesUi.bubbleShape;
                        if (drawable != null) {
                            float f5 = (int) radiusDp;
                            drawable.setBounds((int) (f2 - f5), (int) (f4 - f5), (int) (f2 + f5), (int) (f4 + f5));
                            drawable.draw(canvas);
                        } else {
                            canvas.drawCircle(f2, f4, radiusDp, motionCuesUi.paint);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting
    public final MotionCueState getState() {
        MotionBubble[] motionBubbleArr;
        synchronized (this.lock) {
            try {
                List<MotionCue> list = this.motionCues;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (MotionCue motionCue : list) {
                    MotionBubble motionBubble = new MotionBubble();
                    motionBubble.x = motionCue.getX();
                    motionBubble.y = motionCue.getY();
                    arrayList.add(motionBubble);
                }
                motionBubbleArr = (MotionBubble[]) arrayList.toArray(new MotionBubble[0]);
            } catch (Throwable th) {
                throw th;
            }
        }
        MotionCueState motionCueState = new MotionCueState();
        motionCueState.isStarted = this.isStarted;
        motionCueState.paintColor = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(this.paint.getColor())}, 1));
        motionCueState.bubbleShapeResId = this.bubbleShapeResId;
        MotionCuesSettings motionCuesSettings = this.motionCuesSettings;
        if (motionCuesSettings == null) {
            motionCuesSettings = null;
        }
        motionCueState.horizontalSpacingDp = motionCuesSettings.getHorizontalSpacingDp();
        MotionCuesSettings motionCuesSettings2 = this.motionCuesSettings;
        if (motionCuesSettings2 == null) {
            motionCuesSettings2 = null;
        }
        motionCueState.verticalSpacingDp = motionCuesSettings2.getVerticalSpacingDp();
        MotionCuesSettings motionCuesSettings3 = this.motionCuesSettings;
        if (motionCuesSettings3 == null) {
            motionCuesSettings3 = null;
        }
        motionCueState.marginSizeDp = motionCuesSettings3.getMarginSizeDp();
        MotionCuesSettings motionCuesSettings4 = this.motionCuesSettings;
        motionCueState.radiusDp = (motionCuesSettings4 != null ? motionCuesSettings4 : null).getRadiusDp();
        motionCueState.motionBubbles = motionBubbleArr;
        String str = this.clientPackageName;
        if (str == null) {
            str = "";
        }
        motionCueState.clientPackageName = str;
        return motionCueState;
    }

    public final Drawable loadDrawableFromClient(int i) {
        String str = this.clientPackageName;
        if (str == null) {
            return null;
        }
        try {
            return this.context.createPackageContextAsUser(str, 0, UserHandle.of(this.userId)).getDrawable(i);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "Client package not found: ".concat(str), e);
            return null;
        } catch (Resources.NotFoundException e2) {
            Log.e(TAG, "Drawable resource not found in client package: " + i, e2);
            return null;
        }
    }

    public final void makeBubbles() {
        synchronized (this.lock) {
            try {
                this.motionCues.clear();
                MotionCuesSettings motionCuesSettings = this.motionCuesSettings;
                if (motionCuesSettings == null) {
                    motionCuesSettings = null;
                }
                int iApplyDimension = (int) TypedValue.applyDimension(1, motionCuesSettings.getHorizontalSpacingDp(), this.context.getResources().getDisplayMetrics());
                MotionCuesSettings motionCuesSettings2 = this.motionCuesSettings;
                if (motionCuesSettings2 == null) {
                    motionCuesSettings2 = null;
                }
                int iApplyDimension2 = (int) TypedValue.applyDimension(1, motionCuesSettings2.getVerticalSpacingDp(), this.context.getResources().getDisplayMetrics());
                Point point = this.screenDimensions;
                int i = (point == null ? null : point).y / iApplyDimension2;
                int i2 = i + 1;
                int i3 = ((point == null ? null : point).x / iApplyDimension) + 1;
                if (i2 % 2 != 0) {
                    i2 = i + 2;
                }
                float f = i3 * iApplyDimension;
                this.bubbleGridWidth = f;
                this.bubbleGridHeight = i2 * iApplyDimension2;
                if (point == null) {
                    point = null;
                }
                int i4 = (int) ((f - point.x) / 2.0f);
                for (int i5 = 0; i5 < i2; i5++) {
                    for (int i6 = 0; i6 < i3; i6++) {
                        int i7 = i5 % 2 == 1 ? iApplyDimension / 2 : 0;
                        List<MotionCue> list = this.motionCues;
                        float f2 = ((i6 * iApplyDimension) + i7) - i4;
                        float f3 = i5 * iApplyDimension2;
                        MotionCuesSettings motionCuesSettings3 = this.motionCuesSettings;
                        if (motionCuesSettings3 == null) {
                            motionCuesSettings3 = null;
                        }
                        list.add(new MotionCue(f2, f3, motionCuesSettings3.getRadiusDp()));
                    }
                }
                MotionCuesSettings motionCuesSettings4 = this.motionCuesSettings;
                if (motionCuesSettings4 == null) {
                    motionCuesSettings4 = null;
                }
                float marginSizeDp = motionCuesSettings4.getMarginSizeDp() / 100.0f;
                Point point2 = this.screenDimensions;
                int i8 = (int) ((point2 == null ? null : point2).x * marginSizeDp);
                this.marginLeft = i8;
                if (point2 == null) {
                    point2 = null;
                }
                this.marginRight = point2.x - i8;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void makeOverlayView() {
        OverlayView overlayView = this.overlayView;
        if (overlayView != null && overlayView.isAttachedToWindow()) {
            Log.e(TAG, "Skipping attempt to create overlay. One already exists.");
            return;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2020, 56, -2);
        layoutParams.setTrustedOverlay();
        layoutParams.alpha = 0.8f;
        layoutParams.gravity = 8388659;
        layoutParams.layoutInDisplayCutoutMode = 1;
        layoutParams.setFrameRateBoostOnTouchEnabled(false);
        layoutParams.setFrameRatePowerSavingsBalanced(true);
        OverlayView overlayView2 = new OverlayView(this.context);
        overlayView2.setRequestedFrameRate(30.0f);
        this.windowManager.addView(overlayView2, layoutParams);
        this.overlayView = overlayView2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a  */
    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onConfigChanged(android.content.res.Configuration r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            android.content.res.Configuration r0 = r4.lastConfiguration
            r1 = 0
            if (r0 != 0) goto La
            r2 = r1
            goto Lb
        La:
            r2 = r0
        Lb:
            int r2 = r2.orientation
            int r3 = r5.orientation
            if (r2 != r3) goto L1a
            if (r0 != 0) goto L14
            r0 = r1
        L14:
            int r0 = r0.screenLayout
            int r2 = r5.screenLayout
            if (r0 == r2) goto L4b
        L1a:
            boolean r0 = r4.isStarted
            if (r0 == 0) goto L4b
            java.lang.String r0 = "MotionCuesUi"
            java.lang.String r2 = "Recreating overlay due to orientation/layout change."
            android.util.Log.i(r0, r2)
            r4.stopDrawingAndRemoveView()
            android.view.WindowManager r0 = r4.windowManager
            android.view.WindowMetrics r0 = r0.getCurrentWindowMetrics()
            android.graphics.Point r2 = new android.graphics.Point
            android.graphics.Rect r3 = r0.getBounds()
            int r3 = r3.width()
            android.graphics.Rect r0 = r0.getBounds()
            int r0 = r0.height()
            r2.<init>(r3, r0)
            r4.screenDimensions = r2
            r4.makeOverlayView()
            r4.makeBubbles()
        L4b:
            android.content.res.Configuration r4 = r4.lastConfiguration
            if (r4 != 0) goto L50
            goto L51
        L50:
            r1 = r4
        L51:
            r1.updateFrom(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.motioncues.MotionCuesUi.onConfigChanged(android.content.res.Configuration):void");
    }

    public final void reset$1() {
        this.isStarted = false;
        this.clientPackageName = null;
        this.userId = 0;
        this.motionCuesSettings = DEFAULT_MOTION_CUES_SETTINGS;
        this.bubbleShape = null;
        this.bubbleShapeResId = 0;
        synchronized (this.lock) {
            this.motionCues.clear();
        }
        this.paint.setColor(-7829368);
        this.configurationController.removeCallback(this);
    }

    @VisibleForTesting
    public final void setClientPackageName(String str) {
        this.clientPackageName = str;
    }

    @VisibleForTesting
    public final void setIsStarted(boolean z) {
        this.isStarted = z;
    }

    public final void start(MotionCuesSettings motionCuesSettings, int i, String str) {
        if (this.isStarted) {
            Log.w(TAG, "MotionBubbles already started. Ignoring call to start.");
            return;
        }
        Log.i(TAG, "Starting motion bubbles overlay.");
        this.isStarted = true;
        this.motionCuesSettings = motionCuesSettings;
        this.userId = i;
        this.clientPackageName = str;
        WindowMetrics currentWindowMetrics = this.windowManager.getCurrentWindowMetrics();
        this.screenDimensions = new Point(currentWindowMetrics.getBounds().width(), currentWindowMetrics.getBounds().height());
        makeOverlayView();
        makeBubbles();
        this.lastConfiguration = new Configuration(this.context.getResources().getConfiguration());
        this.configurationController.addCallback(this);
    }

    public final void stopDrawingAndRemoveView() {
        OverlayView overlayView = this.overlayView;
        if (overlayView == null) {
            Log.d(TAG, "OverlayView is null. Ignoring attempt to stop.");
            return;
        }
        try {
            try {
                this.windowManager.removeViewImmediate(overlayView);
                Log.d(TAG, "Overlay view removed.");
            } catch (Exception e) {
                if (!(e instanceof IllegalStateException) && !(e instanceof IllegalArgumentException)) {
                    throw e;
                }
                Log.e(TAG, "Error removing overlay view. isViewAttached: " + overlayView.isAttachedToWindow(), e);
            }
        } finally {
            this.overlayView = null;
        }
    }

    public final void updateBubblePos(float f, float f2) {
        if (!this.isStarted) {
            Log.w(TAG, "Ignoring updateBubblePos call before UI is started.");
            return;
        }
        synchronized (this.lock) {
            for (MotionCue motionCue : this.motionCues) {
                motionCue.setX(motionCue.getX() + f);
                motionCue.setY(motionCue.getY() + f2);
            }
        }
        OverlayView overlayView = this.overlayView;
        if (overlayView != null) {
            overlayView.postInvalidate();
        }
    }

    public final void updateMotionCuesVisualStyle(MotionCuesVisualStyle motionCuesVisualStyle) {
        if (!this.isStarted) {
            Log.w(TAG, "Ignoring updateMotionCuesVisualStyle call before UI is started.");
            return;
        }
        Log.i(TAG, "Updating motion cues data");
        synchronized (this.lock) {
            try {
                this.paint.setColor(motionCuesVisualStyle.getColor());
                Drawable drawableLoadDrawableFromClient = loadDrawableFromClient(motionCuesVisualStyle.getShapeRes());
                this.bubbleShape = drawableLoadDrawableFromClient;
                if (drawableLoadDrawableFromClient != null) {
                    drawableLoadDrawableFromClient.setTint(motionCuesVisualStyle.getColor());
                    this.bubbleShapeResId = motionCuesVisualStyle.getShapeRes();
                } else {
                    Log.w(TAG, "Failed to load provided fetch drawable " + motionCuesVisualStyle.getShapeRes() + ". Using default.");
                    this.bubbleShapeResId = 0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        OverlayView overlayView = this.overlayView;
        if (overlayView != null) {
            overlayView.postInvalidate();
        }
    }
}
