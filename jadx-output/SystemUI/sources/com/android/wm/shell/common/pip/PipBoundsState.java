package com.android.wm.shell.common.pip;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityTaskManager;
import android.app.PictureInPictureParams;
import android.app.PictureInPictureUiState;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.database.ContentObserver;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Debug;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.ArraySet;
import android.util.Log;
import android.util.Size;
import android.util.SparseArray;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.function.TriConsumer;
import com.android.wm.shell.R;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.oplus.pip.util.LogUtil;
import com.oplus.pip2.OplusPipShellExt;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipBoundsState implements PipDisplayLayoutState.DisplayIdListener {
    private static final String ICON_SIZE_DP = "layout_icon_size";
    public static final int NAMED_KCA_LAUNCHER_SHELF = 0;
    public static final int NAMED_KCA_TABLETOP_MODE = 1;
    public static final int STASH_TYPE_BOTTOM = 3;
    public static final int STASH_TYPE_LEFT = 1;
    public static final int STASH_TYPE_NONE = 0;
    public static final int STASH_TYPE_RIGHT = 2;
    public static final int STASH_TYPE_TOP = 4;
    private static final String TAG = "PipBoundsState";
    private float mAspectRatio;
    private float mBoundsScale;

    @NonNull
    private Context mContext;
    public boolean mHasFadeOutPipMenu;
    private boolean mHasUserMovedPip;
    private boolean mHasUserResizedPip;
    private int mImeHeight;
    private boolean mIsImeShowing;
    private boolean mIsShelfShowing;

    @Nullable
    private ComponentName mLastPipComponentName;

    @Nullable
    private Runnable mOnMinimalSizeChangeCallback;

    @Nullable
    private TriConsumer<Boolean, Integer, Boolean> mOnShelfVisibilityChangeCallback;

    @NonNull
    private final PipDisplayLayoutState mPipDisplayLayoutState;

    @Nullable
    private PipReentryState mPipReentryState;
    private int mShelfHeight;

    @NonNull
    private final SizeSpecSource mSizeSpecSource;
    private int mStashOffset;

    @NonNull
    private final Rect mBounds = new Rect();

    @NonNull
    private final Rect mMovementBounds = new Rect();

    @NonNull
    private final Rect mNormalBounds = new Rect();

    @NonNull
    private final Rect mExpandedBounds = new Rect();

    @NonNull
    private final Rect mNormalMovementBounds = new Rect();

    @NonNull
    private final Rect mExpandedMovementBounds = new Rect();

    @NonNull
    private final Rect mRestoreBounds = new Rect();
    private final Point mMaxSize = new Point();
    private final Point mMinSize = new Point();
    private int mStashedState = 0;
    private final LauncherState mLauncherState = new LauncherState();

    @NonNull
    private final MotionBoundsState mMotionBoundsState = new MotionBoundsState();
    private final Set<Rect> mRestrictedKeepClearAreas = new ArraySet();
    private final Set<Rect> mUnrestrictedKeepClearAreas = new ArraySet();
    private final SparseArray<Rect> mNamedUnrestrictedKeepClearAreas = new SparseArray<>();
    private final Map<Consumer<Rect>, Executor> mOnPipExclusionBoundsChangeCallbacks = new HashMap();
    private final List<Consumer<Float>> mOnAspectRatioChangedCallbacks = new ArrayList();
    private final List<Runnable> mOnStashChangedCallbacks = new CopyOnWriteArrayList();
    public final Rect mCachedLauncherShelfHeightKeepClearArea = new Rect();
    private final List<OnPipComponentChangedListener> mOnPipComponentChangedListeners = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LauncherState {
        private int mAppIconSizePx;

        public void dump(PrintWriter printWriter, String str) {
            String strM = Bundler$$ExternalSyntheticOutline0.m(str, "    ");
            StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
            sbM.append(LauncherState.class.getSimpleName());
            printWriter.println(sbM.toString());
            printWriter.println(strM + "getAppIconSizePx=" + getAppIconSizePx());
        }

        public int getAppIconSizePx() {
            return this.mAppIconSizePx;
        }

        public void setAppIconSizePx(int i) {
            String str = PipBoundsState.TAG;
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setAppIconSizePx() called with: appIconSizePx = [", "]+ callers = [");
            sbM.append(Debug.getCallers(2));
            sbM.append("]");
            LogUtil.d(str, sbM.toString());
            this.mAppIconSizePx = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class MotionBoundsState {

        @NonNull
        private final Rect mBoundsInMotion = new Rect();

        @NonNull
        private final Rect mAnimatingToBounds = new Rect();

        public void dump(PrintWriter printWriter, String str) {
            String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
            StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
            sbM.append(MotionBoundsState.class.getSimpleName());
            printWriter.println(sbM.toString());
            printWriter.println(strM + "mBoundsInMotion=" + this.mBoundsInMotion);
            printWriter.println(strM + "mAnimatingToBounds=" + this.mAnimatingToBounds);
        }

        @NonNull
        public Rect getAnimatingToBounds() {
            return this.mAnimatingToBounds;
        }

        @NonNull
        public Rect getBoundsInMotion() {
            return this.mBoundsInMotion;
        }

        public boolean isInMotion() {
            return !this.mBoundsInMotion.isEmpty();
        }

        public void onAllAnimationsEnded() {
            this.mBoundsInMotion.setEmpty();
        }

        public void onPhysicsAnimationEnded() {
            this.mAnimatingToBounds.setEmpty();
        }

        public void setAnimatingToBounds(@NonNull Rect rect) {
            this.mAnimatingToBounds.set(rect);
        }

        public void setBoundsInMotion(@NonNull Rect rect) {
            this.mBoundsInMotion.set(rect);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface NamedKca {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnPipComponentChangedListener {
        void onPipComponentChanged(@Nullable ComponentName componentName, @NonNull ComponentName componentName2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes7.dex */
    final class PipReentryState {
        private static final String TAG = "PipBoundsState$PipReentryState";
        private final float mBoundsScale;
        private final float mSnapFraction;

        public PipReentryState(float f, float f2) {
            this.mBoundsScale = f;
            this.mSnapFraction = f2;
        }

        public void dump(PrintWriter printWriter, String str) {
            String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
            StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
            sbM.append(TAG);
            printWriter.println(sbM.toString());
            printWriter.println(strM + "mBoundsScale=" + this.mBoundsScale);
            printWriter.println(strM + "mSnapFraction=" + this.mSnapFraction);
        }

        public float getBoundsScale() {
            return this.mBoundsScale;
        }

        public float getSnapFraction() {
            return this.mSnapFraction;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface StashType {
    }

    public PipBoundsState(@NonNull Context context, @NonNull SizeSpecSource sizeSpecSource, @NonNull PipDisplayLayoutState pipDisplayLayoutState) {
        this.mContext = context;
        reloadResources();
        initIconSize();
        this.mSizeSpecSource = sizeSpecSource;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.addDisplayIdListener(this);
    }

    private void initIconSize() {
        if (Settings.Secure.getString(this.mContext.getContentResolver(), ICON_SIZE_DP) != null) {
            try {
                this.mLauncherState.setAppIconSizePx(PipUtils.dpToPx((int) Double.parseDouble(r0), this.mContext.getResources().getDisplayMetrics()));
            } catch (NumberFormatException unused) {
            }
        }
        registIconSizeObserver();
    }

    public static boolean isOversizedPipBounds(@Nullable Rect rect, @Nullable Rect rect2) {
        return (rect == null || rect2 == null || rect.isEmpty() || rect2.isEmpty() || ((long) rect.width()) * ((long) rect.height()) < (((long) rect2.width()) * ((long) rect2.height())) / 2) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addPipExclusionBoundsChangeCallback$2(Consumer consumer) {
        consumer.accept(getBounds());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setBounds$1(Rect rect, Consumer consumer, Executor executor) {
        PipBoundsState$$ExternalSyntheticLambda0 pipBoundsState$$ExternalSyntheticLambda0 = new PipBoundsState$$ExternalSyntheticLambda0(0);
        pipBoundsState$$ExternalSyntheticLambda0.f$0 = consumer;
        pipBoundsState$$ExternalSyntheticLambda0.f$1 = rect;
        VarHandle.storeStoreFence();
        executor.execute(pipBoundsState$$ExternalSyntheticLambda0);
    }

    private void registIconSizeObserver() {
        this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor(ICON_SIZE_DP), false, new ContentObserver(null) { // from class: com.android.wm.shell.common.pip.PipBoundsState.1
            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri) {
                super.onChange(z, uri);
                if (uri == null) {
                    return;
                }
                synchronized (PipBoundsState.this.mLauncherState) {
                    try {
                        if (uri.equals(Settings.Secure.getUriFor(PipBoundsState.ICON_SIZE_DP))) {
                            PipBoundsState.this.mLauncherState.setAppIconSizePx(PipUtils.dpToPx((int) Double.parseDouble(Settings.Secure.getString(PipBoundsState.this.mContext.getContentResolver(), PipBoundsState.ICON_SIZE_DP)), PipBoundsState.this.mContext.getResources().getDisplayMetrics()));
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }, -1);
    }

    private void reloadResources() {
        this.mStashOffset = this.mContext.getResources().getDimensionPixelSize(R.dimen.pip_stash_offset);
    }

    public void addOnAspectRatioChangedCallback(@NonNull Consumer<Float> consumer) {
        if (this.mOnAspectRatioChangedCallbacks.contains(consumer)) {
            return;
        }
        this.mOnAspectRatioChangedCallbacks.add(consumer);
        consumer.accept(Float.valueOf(this.mAspectRatio));
    }

    public void addOnPipComponentChangedListener(@NonNull OnPipComponentChangedListener onPipComponentChangedListener) {
        if (this.mOnPipComponentChangedListeners.contains(onPipComponentChangedListener)) {
            return;
        }
        this.mOnPipComponentChangedListeners.add(onPipComponentChangedListener);
    }

    public void addOnStashChangedListener(@NonNull Runnable runnable) {
        if (this.mOnStashChangedCallbacks.contains(runnable)) {
            return;
        }
        this.mOnStashChangedCallbacks.add(runnable);
    }

    public void addPipExclusionBoundsChangeCallback(@NonNull Executor executor, @NonNull Consumer<Rect> consumer) {
        if (consumer != null) {
            this.mOnPipExclusionBoundsChangeCallbacks.put(consumer, executor);
            PipBoundsState$$ExternalSyntheticLambda0 pipBoundsState$$ExternalSyntheticLambda0 = new PipBoundsState$$ExternalSyntheticLambda0(1);
            pipBoundsState$$ExternalSyntheticLambda0.f$1 = this;
            pipBoundsState$$ExternalSyntheticLambda0.f$0 = consumer;
            VarHandle.storeStoreFence();
            executor.execute(pipBoundsState$$ExternalSyntheticLambda0);
        }
    }

    @VisibleForTesting
    public void clearReentryState() {
        this.mPipReentryState = null;
    }

    public void clearRestoreBounds() {
        this.mRestoreBounds.setEmpty();
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        sbM.append(TAG);
        printWriter.println(sbM.toString());
        printWriter.println(strM + "mBounds=" + this.mBounds);
        printWriter.println(strM + "mNormalBounds=" + this.mNormalBounds);
        printWriter.println(strM + "mExpandedBounds=" + this.mExpandedBounds);
        printWriter.println(strM + "mMovementBounds=" + this.mMovementBounds);
        printWriter.println(strM + "mNormalMovementBounds=" + this.mNormalMovementBounds);
        printWriter.println(strM + "mExpandedMovementBounds=" + this.mExpandedMovementBounds);
        printWriter.println(strM + "mLastPipComponentName=" + this.mLastPipComponentName);
        printWriter.println(strM + "mAspectRatio=" + this.mAspectRatio);
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mStashedState=");
        StringBuilder sbM2 = BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(sb, this.mStashedState, printWriter, strM, "mStashOffset="), this.mStashOffset, printWriter, strM, "mIsImeShowing="), this.mIsImeShowing, printWriter, strM, "mImeHeight="), this.mImeHeight, printWriter, strM, "mIsShelfShowing="), this.mIsShelfShowing, printWriter, strM, "mShelfHeight="), this.mShelfHeight, printWriter, strM, "mHasUserMovedPip="), this.mHasUserMovedPip, printWriter, strM, "mHasUserResizedPip="), this.mHasUserResizedPip, printWriter, strM, "mMinSize=");
        sbM2.append(this.mMinSize);
        printWriter.println(sbM2.toString());
        printWriter.println(strM + "mMaxSize=" + this.mMaxSize);
        printWriter.println(strM + "mBoundsScale" + this.mBoundsScale);
        PipReentryState pipReentryState = this.mPipReentryState;
        if (pipReentryState == null) {
            printWriter.println(strM.concat("mPipReentryState=null"));
        } else {
            pipReentryState.dump(printWriter, strM);
        }
        this.mLauncherState.dump(printWriter, strM);
        this.mMotionBoundsState.dump(printWriter, strM);
        this.mSizeSpecSource.dump(printWriter, strM);
    }

    public float getAspectRatio() {
        return this.mAspectRatio;
    }

    @NonNull
    public Rect getBounds() {
        return new Rect(this.mBounds);
    }

    public float getBoundsScale() {
        return this.mBoundsScale;
    }

    @NonNull
    public Rect getDisplayBounds() {
        return this.mPipDisplayLayoutState.getDisplayBounds();
    }

    @NonNull
    public DisplayLayout getDisplayLayout() {
        return this.mPipDisplayLayoutState.getDisplayLayout();
    }

    @NonNull
    public Rect getExpandedBounds() {
        return this.mExpandedBounds;
    }

    @NonNull
    public Rect getExpandedMovementBounds() {
        return this.mExpandedMovementBounds;
    }

    public boolean getFadeOutPipMenu() {
        return this.mHasFadeOutPipMenu;
    }

    public int getImeHeight() {
        return this.mImeHeight;
    }

    @Nullable
    public ComponentName getLastPipComponentName() {
        return this.mLastPipComponentName;
    }

    public LauncherState getLauncherState() {
        return this.mLauncherState;
    }

    public Point getMaxSize() {
        return this.mMaxSize;
    }

    public Point getMinSize() {
        return this.mMinSize;
    }

    @NonNull
    public MotionBoundsState getMotionBoundsState() {
        return this.mMotionBoundsState;
    }

    @NonNull
    public Rect getMovementBounds() {
        return this.mMovementBounds;
    }

    @NonNull
    public Rect getNormalBounds() {
        return this.mNormalBounds;
    }

    @NonNull
    public Rect getNormalMovementBounds() {
        return this.mNormalMovementBounds;
    }

    public int getOverrideMinEdgeSize() {
        return this.mSizeSpecSource.getOverrideMinEdgeSize();
    }

    @Nullable
    public Size getOverrideMinSize() {
        return this.mSizeSpecSource.getOverrideMinSize();
    }

    @Nullable
    public PipReentryState getReentryState() {
        return this.mPipReentryState;
    }

    public Rect getRestoreBounds() {
        return this.mRestoreBounds;
    }

    @NonNull
    public Set<Rect> getRestrictedKeepClearAreas() {
        return this.mRestrictedKeepClearAreas;
    }

    public int getShelfHeight() {
        return this.mShelfHeight;
    }

    public int getStashOffset() {
        return this.mStashOffset;
    }

    public int getStashedState() {
        return this.mStashedState;
    }

    @NonNull
    public Set<Rect> getUnrestrictedKeepClearAreas() {
        if (this.mNamedUnrestrictedKeepClearAreas.size() == 0) {
            return this.mUnrestrictedKeepClearAreas;
        }
        ArraySet arraySet = new ArraySet(this.mUnrestrictedKeepClearAreas);
        for (int i = 0; i < this.mNamedUnrestrictedKeepClearAreas.size(); i++) {
            arraySet.add(this.mNamedUnrestrictedKeepClearAreas.get(this.mNamedUnrestrictedKeepClearAreas.keyAt(i)));
        }
        return arraySet;
    }

    public boolean hasUserMovedPip() {
        return this.mHasUserMovedPip;
    }

    public boolean hasUserResizedPip() {
        return this.mHasUserResizedPip;
    }

    public boolean isImeShowing() {
        return this.mIsImeShowing;
    }

    public boolean isShelfShowing() {
        return this.mIsShelfShowing;
    }

    public boolean isStashed() {
        return this.mStashedState != 0;
    }

    public void mayUseCachedLauncherShelfHeight() {
        if (this.mCachedLauncherShelfHeightKeepClearArea.isEmpty()) {
            return;
        }
        setNamedUnrestrictedKeepClearArea(0, this.mCachedLauncherShelfHeightKeepClearArea);
    }

    public void onConfigurationChanged() {
        reloadResources();
        this.mSizeSpecSource.onConfigurationChanged();
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public void onDisplayIdChanged(@NonNull Context context) {
        this.mContext = context;
        reloadResources();
    }

    public void removeOnAspectRatioChangedCallback(@NonNull Consumer<Float> consumer) {
        if (this.mOnAspectRatioChangedCallbacks.contains(consumer)) {
            this.mOnAspectRatioChangedCallbacks.remove(consumer);
        }
    }

    public void removeOnPipComponentChangedListener(@NonNull OnPipComponentChangedListener onPipComponentChangedListener) {
        if (this.mOnPipComponentChangedListeners.contains(onPipComponentChangedListener)) {
            this.mOnPipComponentChangedListeners.remove(onPipComponentChangedListener);
        }
    }

    public void removeOnStashChangedListener(@NonNull Runnable runnable) {
        this.mOnStashChangedCallbacks.remove(runnable);
    }

    public void removePipExclusionBoundsChangeCallback(@NonNull Consumer<Rect> consumer) {
        if (consumer != null) {
            this.mOnPipExclusionBoundsChangeCallbacks.remove(consumer);
        }
    }

    public void saveReentryState(float f) {
        this.mPipReentryState = new PipReentryState(this.mBoundsScale, f);
    }

    public void setAspectRatio(float f) {
        if (Float.compare(this.mAspectRatio, f) != 0) {
            this.mAspectRatio = f;
            Iterator<Consumer<Float>> it = this.mOnAspectRatioChangedCallbacks.iterator();
            while (it.hasNext()) {
                it.next().accept(Float.valueOf(this.mAspectRatio));
            }
        }
    }

    public void setBounds(@NonNull Rect rect) {
        String str = TAG;
        LogUtil.logWithCaller(str, "setBounds=" + rect);
        if (rect.top < 0) {
            rect.offsetTo(rect.left, 0);
            LogUtil.logE(str, "set valid bounds.");
        }
        this.mBounds.set(rect);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8250554845173108652L, 0L, String.valueOf(rect));
        }
        Map<Consumer<Rect>, Executor> map = this.mOnPipExclusionBoundsChangeCallbacks;
        PipBoundsState$$ExternalSyntheticLambda1 pipBoundsState$$ExternalSyntheticLambda1 = new PipBoundsState$$ExternalSyntheticLambda1();
        pipBoundsState$$ExternalSyntheticLambda1.f$0 = rect;
        VarHandle.storeStoreFence();
        map.forEach(pipBoundsState$$ExternalSyntheticLambda1);
        updateBoundsScale();
    }

    public void setBoundsStateForEntry(ComponentName componentName, ActivityInfo activityInfo, PictureInPictureParams pictureInPictureParams, PipBoundsAlgorithm pipBoundsAlgorithm) {
        pipBoundsAlgorithm.setMobileScreenSharePipParams(componentName, pictureInPictureParams);
        setLastPipComponentName(componentName);
        setAspectRatio(pipBoundsAlgorithm.getAspectRatioOrDefault(pictureInPictureParams));
        setOverrideMinSize(pipBoundsAlgorithm.getMinimalSize(activityInfo));
    }

    public void setExpandedBounds(@NonNull Rect rect) {
        this.mExpandedBounds.set(rect);
    }

    public void setExpandedMovementBounds(@NonNull Rect rect) {
        this.mExpandedMovementBounds.set(rect);
    }

    public void setFadeOutPipMenu(boolean z) {
        this.mHasFadeOutPipMenu = z;
    }

    public void setHasUserMovedPip(boolean z) {
        this.mHasUserMovedPip = z;
        if (z && isImeShowing()) {
            clearRestoreBounds();
        }
    }

    public void setHasUserResizedPip(boolean z) {
        this.mHasUserResizedPip = z;
        if (z && isImeShowing()) {
            clearRestoreBounds();
        }
    }

    public void setImeVisibility(boolean z, int i) {
        this.mIsImeShowing = z;
        this.mImeHeight = i;
        if (z) {
            this.mRestoreBounds.set(getBounds());
        }
    }

    public void setKeepClearAreas(@NonNull Set<Rect> set, @NonNull Set<Rect> set2) {
        this.mRestrictedKeepClearAreas.clear();
        this.mRestrictedKeepClearAreas.addAll(set);
        this.mUnrestrictedKeepClearAreas.clear();
        this.mUnrestrictedKeepClearAreas.addAll(set2);
    }

    public void setLastPipComponentName(@Nullable ComponentName componentName) {
        if (Objects.equals(this.mLastPipComponentName, componentName)) {
            return;
        }
        clearReentryState();
        OplusPipShellExt oplusPipShellExt = OplusPipShellExt.getInstance();
        ComponentName componentName2 = oplusPipShellExt.mCachedUserPipComponent;
        if (componentName2 != null && componentName != null && !componentName2.equals(componentName)) {
            LogUtil.logD("OplusPipShellExt", "onLastPipComponentChanged clear cached=" + oplusPipShellExt.mCachedUserPipComponent + " new=" + componentName);
            oplusPipShellExt.mCachedUserPipBounds.setEmpty();
            oplusPipShellExt.mCachedUserPipRotation = -1;
            oplusPipShellExt.mCachedUserPipComponent = null;
        }
        setHasUserResizedPip(false);
        setHasUserMovedPip(false);
        ComponentName componentName3 = this.mLastPipComponentName;
        this.mLastPipComponentName = componentName;
        Iterator<OnPipComponentChangedListener> it = this.mOnPipComponentChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().onPipComponentChanged(componentName3, this.mLastPipComponentName);
        }
    }

    public void setMaxSize(int i, int i2) {
        this.mMaxSize.set(i, i2);
    }

    public void setMinSize(int i, int i2) {
        this.mMinSize.set(i, i2);
    }

    public void setNamedUnrestrictedKeepClearArea(int i, @Nullable Rect rect) {
        SparseArray<Rect> sparseArray = this.mNamedUnrestrictedKeepClearAreas;
        if (rect == null) {
            sparseArray.remove(i);
            return;
        }
        sparseArray.put(i, rect);
        if (i == 0) {
            this.mCachedLauncherShelfHeightKeepClearArea.set(rect);
        }
    }

    public void setNormalBounds(@NonNull Rect rect) {
        this.mNormalBounds.set(rect);
    }

    public void setNormalMovementBounds(@NonNull Rect rect) {
        this.mNormalMovementBounds.set(rect);
    }

    public void setOnMinimalSizeChangeCallback(@Nullable Runnable runnable) {
        this.mOnMinimalSizeChangeCallback = runnable;
    }

    public void setOnShelfVisibilityChangeCallback(@Nullable TriConsumer<Boolean, Integer, Boolean> triConsumer) {
        this.mOnShelfVisibilityChangeCallback = triConsumer;
    }

    public void setOverrideMinSize(@Nullable Size size) {
        Runnable runnable;
        if (size != null) {
            Size defaultSize = this.mSizeSpecSource.getDefaultSize(getAspectRatio());
            if (size.getWidth() > defaultSize.getWidth() || size.getHeight() > defaultSize.getHeight()) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                    ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2952349473808633476L, 0L, String.valueOf(size), String.valueOf(defaultSize));
                    return;
                }
                return;
            }
        }
        boolean zEquals = Objects.equals(size, getOverrideMinSize());
        this.mSizeSpecSource.setOverrideMinSize(size);
        if (zEquals || (runnable = this.mOnMinimalSizeChangeCallback) == null) {
            return;
        }
        runnable.run();
    }

    public void setShelfVisibility(boolean z, int i, boolean z2) {
        if ((z && i > 0) == this.mIsShelfShowing && i == this.mShelfHeight) {
            return;
        }
        this.mIsShelfShowing = z;
        this.mShelfHeight = i;
        TriConsumer<Boolean, Integer, Boolean> triConsumer = this.mOnShelfVisibilityChangeCallback;
        if (triConsumer != null) {
            triConsumer.accept(Boolean.valueOf(z), Integer.valueOf(this.mShelfHeight), Boolean.valueOf(z2));
        }
    }

    public void setStashed(int i) {
        if (this.mStashedState == i) {
            return;
        }
        this.mStashedState = i;
        try {
            ActivityTaskManager.getService().onPictureInPictureUiStateChanged(new PictureInPictureUiState(i != 0), this.mPipDisplayLayoutState.getDisplayId());
        } catch (RemoteException | IllegalStateException unused) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6744113849991380724L, 0L, String.valueOf(TAG));
            }
        }
        Iterator<Runnable> it = this.mOnStashChangedCallbacks.iterator();
        while (it.hasNext()) {
            try {
                it.next().run();
            } catch (Exception e) {
                Log.w(TAG, "onStashChanged callback failed", e);
            }
        }
    }

    public void updateBoundsScale() {
        this.mBoundsScale = Math.min(this.mBounds.width() / this.mMaxSize.x, 1.0f);
    }

    public void updateMinMaxSize(float f) {
        Size minSize = this.mSizeSpecSource.getMinSize(f);
        this.mMinSize.set(minSize.getWidth(), minSize.getHeight());
        Size maxSize = this.mSizeSpecSource.getMaxSize(f);
        this.mMaxSize.set(maxSize.getWidth(), maxSize.getHeight());
    }

    public void setShelfVisibility(boolean z, int i) {
        setShelfVisibility(z, i, true);
    }
}
