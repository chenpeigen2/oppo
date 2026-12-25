package com.android.wm.shell.common.pip;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.PictureInPictureParams;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.SystemProperties;
import android.util.DisplayMetrics;
import android.util.Rational;
import android.util.Size;
import android.view.Gravity;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.oplus.pip.util.LogUtil;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipBoundsAlgorithm implements PipDisplayLayoutState.DisplayIdListener {
    private static final float INVALID_SNAP_FRACTION = -1.0f;
    private static final String TAG = "PipBoundsAlgorithm";

    @NonNull
    private final Context mContext;
    private float mDefaultAspectRatio;
    private int mDefaultStackGravity;
    private float mMaxAspectRatio;
    private float mMinAspectRatio;
    private Rect mMobileScreenShareRect;
    private int mMobileScreenShareStackGravity;

    @NonNull
    private final PipBoundsState mPipBoundsState;

    @Nullable
    private final PipDesktopState mPipDesktopState;

    @NonNull
    protected final PipDisplayLayoutState mPipDisplayLayoutState;
    private final PipKeepClearAlgorithmInterface mPipKeepClearAlgorithm;

    @NonNull
    protected final SizeSpecSource mSizeSpecSource;
    private final PipSnapAlgorithm mSnapAlgorithm;
    private int mStackGravity;
    private static final String MOBILE_SCREEN_SHARE_TARGET = SystemProperties.get("com.mobile.customized.cpn", "com.android.incallui/.OplusInCallActivity");
    private static boolean sIsMobileScreenSharePip = false;

    public PipBoundsAlgorithm(Context context, @NonNull PipBoundsState pipBoundsState, @NonNull PipSnapAlgorithm pipSnapAlgorithm, @NonNull PipKeepClearAlgorithmInterface pipKeepClearAlgorithmInterface, @NonNull PipDisplayLayoutState pipDisplayLayoutState, @Nullable PipDesktopState pipDesktopState, @NonNull SizeSpecSource sizeSpecSource) throws Resources.NotFoundException, NumberFormatException {
        this.mContext = context;
        this.mPipBoundsState = pipBoundsState;
        this.mSnapAlgorithm = pipSnapAlgorithm;
        this.mPipKeepClearAlgorithm = pipKeepClearAlgorithmInterface;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.addDisplayIdListener(this);
        this.mPipDesktopState = pipDesktopState;
        this.mSizeSpecSource = sizeSpecSource;
        reloadResources(context);
        pipBoundsState.setAspectRatio(this.mDefaultAspectRatio);
    }

    private int dpToPx(float f, DisplayMetrics displayMetrics) {
        return PipUtils.dpToPx(f, displayMetrics);
    }

    private Rect getDefaultBounds(float f, Size size) {
        Rect rect;
        if (sIsMobileScreenSharePip && (rect = this.mMobileScreenShareRect) != null && !rect.isEmpty()) {
            LogUtil.d(TAG, "for mobile screen sharing, returns a fixed bounds");
            return this.mMobileScreenShareRect;
        }
        Rect rect2 = new Rect();
        if (f != -1.0f && size != null) {
            rect2.set(0, 0, size.getWidth(), size.getHeight());
            this.mSnapAlgorithm.applySnapFraction(rect2, getMovementBounds(rect2), f);
            return rect2;
        }
        Rect rect3 = new Rect();
        getInsetBounds(rect3);
        Size defaultSize = this.mSizeSpecSource.getDefaultSize(this.mDefaultAspectRatio);
        if (sIsMobileScreenSharePip) {
            this.mStackGravity = this.mMobileScreenShareStackGravity;
        } else {
            this.mStackGravity = this.mDefaultStackGravity;
        }
        if (f == -1.0f) {
            Gravity.apply(this.mStackGravity, defaultSize.getWidth(), defaultSize.getHeight(), rect3, 0, Math.max(this.mPipBoundsState.isImeShowing() ? this.mPipBoundsState.getImeHeight() : 0, this.mPipBoundsState.isShelfShowing() ? this.mPipBoundsState.getShelfHeight() : 0), rect2);
            return rect2;
        }
        rect2.set(0, 0, defaultSize.getWidth(), defaultSize.getHeight());
        this.mSnapAlgorithm.applySnapFraction(rect2, getMovementBounds(rect2), f);
        return rect2;
    }

    private int getOverrideMinEdgeSize() {
        return this.mSizeSpecSource.getOverrideMinEdgeSize();
    }

    public static Rect getValidSourceHintRect(PictureInPictureParams pictureInPictureParams, Rect rect) {
        Rect sourceRectHint = (pictureInPictureParams == null || !pictureInPictureParams.hasSourceBoundsHint()) ? null : pictureInPictureParams.getSourceRectHint();
        if (sourceRectHint == null || !rect.contains(sourceRectHint)) {
            return null;
        }
        return sourceRectHint;
    }

    public static boolean isMobileScreenSharePip() {
        return sIsMobileScreenSharePip;
    }

    public static boolean isSourceRectHintValidForEnterPip(Rect rect, Rect rect2) {
        if (rect == null || rect.isEmpty()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 195527804713777749L, 0L, null);
            }
            return false;
        }
        if (rect.width() <= rect2.width() || rect.height() <= rect2.height()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3421291399359087650L, 0L, String.valueOf(rect), String.valueOf(rect2));
            }
            return false;
        }
        if (PictureInPictureParams.isSameAspectRatio(rect2, new Rational(rect.width(), rect.height()))) {
            return true;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4209504781583464887L, 0L, String.valueOf(rect), String.valueOf(rect2));
        }
        return false;
    }

    private void reloadResources(Context context) throws Resources.NotFoundException, NumberFormatException {
        Resources resources = context.getResources();
        this.mDefaultAspectRatio = resources.getFloat(R.dimen.config_pictureInPictureDefaultAspectRatio);
        this.mDefaultStackGravity = resources.getInteger(R.integer.config_defaultPictureInPictureGravity);
        this.mMobileScreenShareStackGravity = resources.getInteger(R.integer.config_mobileScreenSharePictureInPictureGravity);
        String string = resources.getString(R.string.config_defaultPictureInPictureScreenEdgeInsets);
        if (!string.isEmpty()) {
            Size.parseSize(string);
        }
        this.mMinAspectRatio = resources.getFloat(android.R.dimen.datepicker_selected_date_year_size);
        this.mMaxAspectRatio = resources.getFloat(android.R.dimen.datepicker_selected_date_month_size);
    }

    public static void resetMobileScreenSharePip() {
        sIsMobileScreenSharePip = false;
    }

    private Rect transformBoundsToAspectRatioIfValid(Rect rect, float f, boolean z, boolean z2) {
        Rect rect2 = new Rect(rect);
        if (isValidPictureInPictureAspectRatio(f)) {
            transformBoundsToAspectRatio(rect2, f, z, z2);
        }
        return rect2;
    }

    public Rect adjustNormalBoundsToFitMenu(@NonNull Rect rect, @Nullable Size size) {
        int height;
        int iRound;
        if (size == null) {
            return rect;
        }
        if (rect.width() >= size.getWidth() && rect.height() >= size.getHeight()) {
            return rect;
        }
        Rect rect2 = new Rect();
        boolean z = size.getWidth() > rect.width();
        boolean z2 = size.getHeight() > rect.height();
        if (z && z2) {
            if (size.getWidth() / rect.width() > size.getHeight() / rect.height()) {
                iRound = size.getWidth();
                height = Math.round(iRound / this.mPipBoundsState.getAspectRatio());
            } else {
                height = size.getHeight();
                iRound = Math.round(this.mPipBoundsState.getAspectRatio() * height);
            }
        } else if (z) {
            iRound = size.getWidth();
            height = Math.round(iRound / this.mPipBoundsState.getAspectRatio());
        } else {
            height = size.getHeight();
            iRound = Math.round(this.mPipBoundsState.getAspectRatio() * height);
        }
        rect2.set(0, 0, iRound, height);
        transformBoundsToAspectRatio(rect2, this.mPipBoundsState.getAspectRatio(), true, true);
        return rect2;
    }

    public void applySnapFraction(Rect rect, float f) {
        this.mSnapAlgorithm.applySnapFraction(rect, getMovementBounds(rect), f);
    }

    public boolean checkBoundsAspectRatio(Rect rect, float f) {
        if (rect == null || rect.height() == 0) {
            return false;
        }
        return Math.abs((((float) rect.width()) / ((float) rect.height())) - f) <= 0.01f;
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        sbM.append(TAG);
        printWriter.println(sbM.toString());
        printWriter.println(strM + "mDefaultAspectRatio=" + this.mDefaultAspectRatio);
        printWriter.println(strM + "mMinAspectRatio=" + this.mMinAspectRatio);
        printWriter.println(strM + "mMaxAspectRatio=" + this.mMaxAspectRatio);
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mDefaultStackGravity=");
        StringBuilder sbM2 = PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(sb, this.mDefaultStackGravity, printWriter, strM, "mSnapAlgorithm");
        sbM2.append(this.mSnapAlgorithm);
        printWriter.println(sbM2.toString());
    }

    public Rect getAdjustedDestinationBounds(Rect rect, float f) {
        return transformBoundsToAspectRatioIfValid(rect, f, true, false);
    }

    public float getAspectRatioOrDefault(@Nullable PictureInPictureParams pictureInPictureParams) {
        return (pictureInPictureParams == null || !pictureInPictureParams.hasSetAspectRatio()) ? getDefaultAspectRatio() : pictureInPictureParams.getAspectRatioFloat();
    }

    public float getDefaultAspectRatio() {
        return this.mDefaultAspectRatio;
    }

    public Rect getEntryDestinationBounds() {
        Rect entryDestinationBoundsIgnoringKeepClearAreas = getEntryDestinationBoundsIgnoringKeepClearAreas();
        if (sIsMobileScreenSharePip) {
            return entryDestinationBoundsIgnoringKeepClearAreas;
        }
        Rect rect = new Rect();
        getInsetBounds(rect);
        return this.mPipKeepClearAlgorithm.findUnoccludedPosition(entryDestinationBoundsIgnoringKeepClearAreas, this.mPipBoundsState.getRestrictedKeepClearAreas(), this.mPipBoundsState.getUnrestrictedKeepClearAreas(), rect);
    }

    public Rect getEntryDestinationBoundsIgnoringKeepClearAreas() {
        PipBoundsState.PipReentryState reentryState = this.mPipBoundsState.getReentryState();
        Rect defaultBounds = getDefaultBounds();
        if (reentryState != null) {
            defaultBounds.set(getDefaultBounds(reentryState.getSnapFraction(), new Size(Math.round(this.mPipBoundsState.getMaxSize().x * reentryState.getBoundsScale()), Math.round(this.mPipBoundsState.getMaxSize().y * reentryState.getBoundsScale()))));
        }
        if (!sIsMobileScreenSharePip) {
            return transformBoundsToAspectRatioIfValid(defaultBounds, this.mPipBoundsState.getAspectRatio(), false, reentryState != null);
        }
        LogUtil.d(TAG, "currently mobile screen sharing, return bounds: " + defaultBounds);
        return defaultBounds;
    }

    public void getInsetBounds(Rect rect) {
        rect.set(this.mPipDisplayLayoutState.getInsetBounds());
    }

    public Size getMinimalSize(ActivityInfo activityInfo) {
        ActivityInfo.WindowLayout windowLayout;
        if (activityInfo == null || (windowLayout = activityInfo.windowLayout) == null) {
            return null;
        }
        DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
        int minWidth = windowLayout.getMinWidth(displayMetrics);
        int minHeight = windowLayout.getMinHeight(displayMetrics);
        if (minWidth <= 0 || minHeight <= 0) {
            return null;
        }
        return new Size(Math.max(minWidth, getOverrideMinEdgeSize()), Math.max(minHeight, getOverrideMinEdgeSize()));
    }

    public void getMovementBounds(Rect rect, Rect rect2, Rect rect3, int i) {
        rect3.set(rect2);
        rect3.right = Math.max(rect2.left, rect2.right - rect.width());
        rect3.bottom = Math.max(rect2.top, rect2.bottom - rect.height()) - i;
    }

    public Rect getNormalBounds() {
        return transformBoundsToAspectRatioIfValid(getDefaultBounds(), this.mPipBoundsState.getAspectRatio(), false, false);
    }

    public PipSnapAlgorithm getSnapAlgorithm() {
        return this.mSnapAlgorithm;
    }

    public float getSnapFraction(Rect rect) {
        return getSnapFraction(rect, getMovementBounds(rect));
    }

    public boolean isValidPictureInPictureAspectRatio(float f) {
        return Float.compare(this.mMinAspectRatio, f) <= 0 && Float.compare(f, this.mMaxAspectRatio) <= 0;
    }

    public void onConfigurationChanged(Context context) {
        reloadResources(context);
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public void onDisplayIdChanged(@NonNull Context context) throws Resources.NotFoundException, NumberFormatException {
        reloadResources(context);
    }

    public void resetMobileScreenShareRect() {
        this.mMobileScreenShareRect = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:10:0x0026, B:12:0x002e, B:14:0x0049, B:16:0x004f, B:21:0x0062, B:19:0x005b, B:20:0x005e), top: B:25:0x0026 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setMobileScreenSharePipParams(android.content.ComponentName r7, android.app.PictureInPictureParams r8) {
        /*
            r6 = this;
            java.lang.String r0 = "mMobileScreenShareRect = "
            r1 = 0
            if (r7 == 0) goto Lb
            java.lang.String r7 = r7.flattenToShortString()
            goto Lc
        Lb:
            r7 = r1
        Lc:
            java.lang.String r2 = com.android.wm.shell.common.pip.PipBoundsAlgorithm.TAG
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "setMobileScreenSharePipParams, realActivity = "
            r3.<init>(r4)
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            com.oplus.pip.util.LogUtil.d(r2, r3)
            java.lang.Class<com.android.wm.shell.common.pip.PipBoundsAlgorithm> r3 = com.android.wm.shell.common.pip.PipBoundsAlgorithm.class
            monitor-enter(r3)
            r4 = 0
            if (r8 == 0) goto L5e
            java.lang.String r5 = com.android.wm.shell.common.pip.PipBoundsAlgorithm.MOBILE_SCREEN_SHARE_TARGET     // Catch: java.lang.Throwable -> L59
            boolean r7 = r5.equals(r7)     // Catch: java.lang.Throwable -> L59
            if (r7 == 0) goto L5e
            android.graphics.Rect r7 = r8.getSourceRectHint()     // Catch: java.lang.Throwable -> L59
            r6.mMobileScreenShareRect = r7     // Catch: java.lang.Throwable -> L59
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L59
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L59
            android.graphics.Rect r8 = r6.mMobileScreenShareRect     // Catch: java.lang.Throwable -> L59
            r7.append(r8)     // Catch: java.lang.Throwable -> L59
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L59
            com.oplus.pip.util.LogUtil.d(r2, r7)     // Catch: java.lang.Throwable -> L59
            android.graphics.Rect r6 = r6.mMobileScreenShareRect     // Catch: java.lang.Throwable -> L59
            if (r6 == 0) goto L5b
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> L59
            if (r6 != 0) goto L5b
            r6 = 1
            com.android.wm.shell.common.pip.PipBoundsAlgorithm.sIsMobileScreenSharePip = r6     // Catch: java.lang.Throwable -> L59
            java.lang.String r6 = "sIsMobileScreenSharePip set to true"
            com.oplus.pip.util.LogUtil.d(r2, r6)     // Catch: java.lang.Throwable -> L59
            goto L62
        L59:
            r6 = move-exception
            goto L64
        L5b:
            com.android.wm.shell.common.pip.PipBoundsAlgorithm.sIsMobileScreenSharePip = r4     // Catch: java.lang.Throwable -> L59
            goto L62
        L5e:
            r6.mMobileScreenShareRect = r1     // Catch: java.lang.Throwable -> L59
            com.android.wm.shell.common.pip.PipBoundsAlgorithm.sIsMobileScreenSharePip = r4     // Catch: java.lang.Throwable -> L59
        L62:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L59
            return
        L64:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L59
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.pip.PipBoundsAlgorithm.setMobileScreenSharePipParams(android.content.ComponentName, android.app.PictureInPictureParams):void");
    }

    public void snapToMovementBoundsEdge(Rect rect, DisplayLayout displayLayout) {
        Rect movementBounds = getMovementBounds(rect, true, displayLayout);
        int i = rect.left;
        int iMax = Math.max(movementBounds.top, Math.min(rect.top, movementBounds.bottom));
        boolean zIsFreeFloatingPipEnabled = this.mPipDesktopState.isFreeFloatingPipEnabled();
        int i2 = movementBounds.left;
        if (!zIsFreeFloatingPipEnabled) {
            rect.offsetTo(Math.abs(i - i2) < Math.abs(movementBounds.right - i) ? movementBounds.left : movementBounds.right, iMax);
            return;
        }
        if (i < i2) {
            i = i2;
        } else {
            int i3 = movementBounds.right;
            if (i > i3) {
                i = i3;
            }
        }
        rect.offsetTo(i, iMax);
    }

    public void transformBoundsToAspectRatio(Rect rect, float f, boolean z, boolean z2) {
        float snapFraction = this.mSnapAlgorithm.getSnapFraction(rect, getMovementBounds(rect), this.mPipBoundsState.getStashedState());
        Size sizeForAspectRatio = (z || z2) ? this.mSizeSpecSource.getSizeForAspectRatio(new Size(rect.width(), rect.height()), f) : this.mSizeSpecSource.getDefaultSize(f);
        int iCenterX = (int) (rect.centerX() - (sizeForAspectRatio.getWidth() / 2.0f));
        int iCenterY = (int) (rect.centerY() - (sizeForAspectRatio.getHeight() / 2.0f));
        rect.set(iCenterX, iCenterY, sizeForAspectRatio.getWidth() + iCenterX, sizeForAspectRatio.getHeight() + iCenterY);
        PipDesktopState pipDesktopState = this.mPipDesktopState;
        if (pipDesktopState == null || !pipDesktopState.isFreeFloatingPipEnabled()) {
            this.mSnapAlgorithm.applySnapFraction(rect, getMovementBounds(rect), snapFraction);
        }
    }

    public float getSnapFraction(Rect rect, Rect rect2) {
        return this.mSnapAlgorithm.getSnapFraction(rect, rect2);
    }

    public void getInsetBounds(Rect rect, DisplayLayout displayLayout) {
        rect.set(this.mPipDisplayLayoutState.getInsetBounds(displayLayout));
    }

    @Nullable
    public static Rect getValidSourceHintRect(PictureInPictureParams pictureInPictureParams, Rect rect, Rect rect2) {
        Rect validSourceHintRect = getValidSourceHintRect(pictureInPictureParams, rect);
        if (isSourceRectHintValidForEnterPip(validSourceHintRect, rect2)) {
            return validSourceHintRect;
        }
        return null;
    }

    public Rect getMovementBounds(Rect rect, boolean z, DisplayLayout displayLayout) {
        Rect rect2 = new Rect();
        getInsetBounds(rect2, displayLayout);
        getMovementBounds(rect, rect2, rect2, (z && this.mPipBoundsState.isImeShowing()) ? this.mPipBoundsState.getImeHeight() : 0);
        return rect2;
    }

    public Rect getMovementBounds(Rect rect) {
        return getMovementBounds(rect, true, this.mPipDisplayLayoutState.getDisplayLayout());
    }

    public void snapToMovementBoundsEdge(Rect rect) {
        snapToMovementBoundsEdge(rect, this.mPipDisplayLayoutState.getDisplayLayout());
    }

    public Rect getDefaultBounds() {
        return getDefaultBounds(-1.0f, null);
    }
}
