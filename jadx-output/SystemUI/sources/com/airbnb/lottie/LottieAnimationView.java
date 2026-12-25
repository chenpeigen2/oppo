package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.ActivityCompat;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.utils.LottieValueAnimator;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import com.android.systemui.R;
import com.android.systemui.log.table.TableChange;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipInputStream;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final LottieAnimationView$$ExternalSyntheticLambda1 DEFAULT_FAILURE_LISTENER = new LottieAnimationView$$ExternalSyntheticLambda1();
    public String animationName;
    public int animationResId;
    public boolean autoPlay;
    public boolean cacheComposition;
    public LottieTask compositionTask;
    public LottieListener failureListener;
    public int fallbackResource;
    public boolean ignoreUnschedule;
    public final WeakFailureListener loadedListener;
    public final LottieDrawable lottieDrawable;
    public final Set lottieOnCompositionLoadedListeners;
    public final Set userActionsTaken;
    public final WeakFailureListener wrappedFailureListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public String animationName;
        public int animationResId;
        public String imageAssetsFolder;
        public boolean isAnimating;
        public float progress;
        public int repeatCount;
        public int repeatMode;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.airbnb.lottie.LottieAnimationView$SavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.animationName = parcel.readString();
                savedState.progress = parcel.readFloat();
                savedState.isAnimating = parcel.readInt() == 1;
                savedState.imageAssetsFolder = parcel.readString();
                savedState.repeatMode = parcel.readInt();
                savedState.repeatCount = parcel.readInt();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.animationName);
            parcel.writeFloat(this.progress);
            parcel.writeInt(this.isAnimating ? 1 : 0);
            parcel.writeString(this.imageAssetsFolder);
            parcel.writeInt(this.repeatMode);
            parcel.writeInt(this.repeatCount);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    final class UserActionTaken {
        public static final /* synthetic */ UserActionTaken[] $VALUES;
        public static final UserActionTaken PLAY_OPTION;
        public static final UserActionTaken SET_ANIMATION;
        public static final UserActionTaken SET_IMAGE_ASSETS;
        public static final UserActionTaken SET_PROGRESS;
        public static final UserActionTaken SET_REPEAT_COUNT;
        public static final UserActionTaken SET_REPEAT_MODE;

        static {
            UserActionTaken userActionTaken = new UserActionTaken("SET_ANIMATION", 0);
            SET_ANIMATION = userActionTaken;
            UserActionTaken userActionTaken2 = new UserActionTaken("SET_PROGRESS", 1);
            SET_PROGRESS = userActionTaken2;
            UserActionTaken userActionTaken3 = new UserActionTaken("SET_REPEAT_MODE", 2);
            SET_REPEAT_MODE = userActionTaken3;
            UserActionTaken userActionTaken4 = new UserActionTaken("SET_REPEAT_COUNT", 3);
            SET_REPEAT_COUNT = userActionTaken4;
            UserActionTaken userActionTaken5 = new UserActionTaken("SET_IMAGE_ASSETS", 4);
            SET_IMAGE_ASSETS = userActionTaken5;
            UserActionTaken userActionTaken6 = new UserActionTaken("PLAY_OPTION", 5);
            PLAY_OPTION = userActionTaken6;
            $VALUES = new UserActionTaken[]{userActionTaken, userActionTaken2, userActionTaken3, userActionTaken4, userActionTaken5, userActionTaken6};
        }

        public static UserActionTaken valueOf(String str) {
            return (UserActionTaken) Enum.valueOf(UserActionTaken.class, str);
        }

        public static UserActionTaken[] values() {
            return (UserActionTaken[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class WeakFailureListener implements LottieListener {
        public final /* synthetic */ int $r8$classId;
        public final WeakReference targetReference;

        public WeakFailureListener(LottieAnimationView lottieAnimationView, int i) {
            this.$r8$classId = i;
            switch (i) {
                case 1:
                    this.targetReference = new WeakReference(lottieAnimationView);
                    break;
                default:
                    this.targetReference = new WeakReference(lottieAnimationView);
                    break;
            }
        }

        @Override // com.airbnb.lottie.LottieListener
        public final void onResult(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    Throwable th = (Throwable) obj;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) this.targetReference.get();
                    if (lottieAnimationView != null) {
                        int i = lottieAnimationView.fallbackResource;
                        if (i != 0) {
                            lottieAnimationView.setImageResource(i);
                        }
                        LottieListener lottieListener = lottieAnimationView.failureListener;
                        if (lottieListener == null) {
                            lottieListener = LottieAnimationView.DEFAULT_FAILURE_LISTENER;
                        }
                        lottieListener.onResult(th);
                        break;
                    }
                    break;
                default:
                    LottieComposition lottieComposition = (LottieComposition) obj;
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) this.targetReference.get();
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setComposition(lottieComposition);
                        break;
                    }
                    break;
            }
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.loadedListener = new WeakFailureListener(this, 1);
        this.wrappedFailureListener = new WeakFailureListener(this, 0);
        this.fallbackResource = 0;
        this.lottieDrawable = new LottieDrawable();
        this.ignoreUnschedule = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.userActionsTaken = new HashSet();
        this.lottieOnCompositionLoadedListeners = new HashSet();
        init(null, R.attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(LottieTask lottieTask) {
        LottieResult result = lottieTask.getResult();
        LottieDrawable lottieDrawable = this.lottieDrawable;
        if (result != null && lottieDrawable == getDrawable() && lottieDrawable.getComposition() == result.getValue()) {
            return;
        }
        this.userActionsTaken.add(UserActionTaken.SET_ANIMATION);
        this.lottieDrawable.clearComposition();
        cancelLoaderTask();
        lottieTask.addListener(this.loadedListener);
        lottieTask.addFailureListener(this.wrappedFailureListener);
        this.compositionTask = lottieTask;
    }

    public void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.animator.addListener(animatorListener);
    }

    public void addAnimatorPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.lottieDrawable.animator.addPauseListener(animatorPauseListener);
    }

    public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.lottieDrawable.animator.addUpdateListener(animatorUpdateListener);
    }

    public boolean addLottieOnCompositionLoadedListener(LottieOnCompositionLoadedListener lottieOnCompositionLoadedListener) {
        LottieComposition composition = getComposition();
        if (composition != null) {
            lottieOnCompositionLoadedListener.onCompositionLoaded(composition);
        }
        return this.lottieOnCompositionLoadedListeners.add(lottieOnCompositionLoadedListener);
    }

    public <T> void addValueCallback(KeyPath keyPath, T t, final SimpleLottieValueCallback simpleLottieValueCallback) {
        this.lottieDrawable.addValueCallback(keyPath, t, new LottieValueCallback() { // from class: com.airbnb.lottie.LottieAnimationView.1
            @Override // com.airbnb.lottie.value.LottieValueCallback
            public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                return simpleLottieValueCallback.getValue(lottieFrameInfo);
            }
        });
    }

    public void cancelAnimation() {
        this.autoPlay = false;
        this.userActionsTaken.add(UserActionTaken.PLAY_OPTION);
        LottieDrawable lottieDrawable = this.lottieDrawable;
        lottieDrawable.lazyCompositionTasks.clear();
        lottieDrawable.animator.cancel();
        if (lottieDrawable.isVisible()) {
            return;
        }
        lottieDrawable.onVisibleAction = LottieDrawable.OnVisibleAction.NONE;
    }

    public final void cancelLoaderTask() {
        LottieTask lottieTask = this.compositionTask;
        if (lottieTask != null) {
            WeakFailureListener weakFailureListener = this.loadedListener;
            synchronized (lottieTask) {
                lottieTask.successListeners.remove(weakFailureListener);
            }
            LottieTask lottieTask2 = this.compositionTask;
            WeakFailureListener weakFailureListener2 = this.wrappedFailureListener;
            synchronized (lottieTask2) {
                lottieTask2.failureListeners.remove(weakFailureListener2);
            }
        }
    }

    public <T> void clearValueCallback(KeyPath keyPath, T t) {
        this.lottieDrawable.addValueCallback(keyPath, t, null);
    }

    @Deprecated
    public void disableExtraScaleModeInFitXY() {
        this.lottieDrawable.getClass();
    }

    public void enableFeatureFlag(LottieFeatureFlag lottieFeatureFlag, boolean z) {
        this.lottieDrawable.enableFeatureFlag(lottieFeatureFlag, z);
    }

    public void enableMergePathsForKitKatAndAbove(boolean z) {
        this.lottieDrawable.enableFeatureFlag(LottieFeatureFlag.MergePathsApi19, z);
    }

    public AsyncUpdates getAsyncUpdates() {
        return this.lottieDrawable.getAsyncUpdates();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.lottieDrawable.getAsyncUpdatesEnabled();
    }

    public boolean getClipTextToBoundingBox() {
        return this.lottieDrawable.getClipTextToBoundingBox();
    }

    public boolean getClipToCompositionBounds() {
        return this.lottieDrawable.getClipToCompositionBounds();
    }

    public LottieComposition getComposition() {
        Drawable drawable = getDrawable();
        LottieDrawable lottieDrawable = this.lottieDrawable;
        if (drawable == lottieDrawable) {
            return lottieDrawable.getComposition();
        }
        return null;
    }

    public long getDuration() {
        LottieComposition composition = getComposition();
        if (composition != null) {
            return (long) composition.getDuration();
        }
        return 0L;
    }

    public int getFrame() {
        return this.lottieDrawable.getFrame();
    }

    public String getImageAssetsFolder() {
        return this.lottieDrawable.getImageAssetsFolder();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.lottieDrawable.getMaintainOriginalImageBounds();
    }

    public float getMaxFrame() {
        return this.lottieDrawable.getMaxFrame();
    }

    public float getMinFrame() {
        return this.lottieDrawable.getMinFrame();
    }

    public PerformanceTracker getPerformanceTracker() {
        return this.lottieDrawable.getPerformanceTracker();
    }

    public float getProgress() {
        return this.lottieDrawable.getProgress();
    }

    public RenderMode getRenderMode() {
        return this.lottieDrawable.getRenderMode();
    }

    public int getRepeatCount() {
        return this.lottieDrawable.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.lottieDrawable.getRepeatMode();
    }

    public float getSpeed() {
        return this.lottieDrawable.getSpeed();
    }

    public boolean hasMasks() {
        CompositionLayer compositionLayer = this.lottieDrawable.compositionLayer;
        return compositionLayer != null && compositionLayer.hasMasks();
    }

    public boolean hasMatte() {
        boolean zBooleanValue;
        CompositionLayer compositionLayer = this.lottieDrawable.compositionLayer;
        if (compositionLayer == null) {
            return false;
        }
        if (compositionLayer.hasMatte == null) {
            if (compositionLayer.matteLayer != null) {
                compositionLayer.hasMatte = Boolean.TRUE;
            } else {
                for (int size = ((ArrayList) compositionLayer.layers).size() - 1; size >= 0; size--) {
                    if (((BaseLayer) ((ArrayList) compositionLayer.layers).get(size)).matteLayer != null) {
                        compositionLayer.hasMatte = Boolean.TRUE;
                    }
                }
                compositionLayer.hasMatte = Boolean.FALSE;
                zBooleanValue = compositionLayer.hasMatte.booleanValue();
            }
            zBooleanValue = true;
            break;
        } else {
            zBooleanValue = compositionLayer.hasMatte.booleanValue();
        }
        return zBooleanValue;
    }

    public final void init(AttributeSet attributeSet, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i, 0);
        this.cacheComposition = typedArrayObtainStyledAttributes.getBoolean(2, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(9);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(19);
        if (zHasValue && zHasValue2) {
            Path$$ExternalSyntheticBUOutline0.m("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            return;
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(14, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(9);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(19)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(8, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(1, false)) {
            this.autoPlay = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(12, false)) {
            this.lottieDrawable.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(17, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(16)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(16, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(18, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(4, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(3, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(6));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(11));
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(13);
        float f = typedArrayObtainStyledAttributes.getFloat(13, 0.0f);
        if (zHasValue4) {
            this.userActionsTaken.add(UserActionTaken.SET_PROGRESS);
        }
        this.lottieDrawable.setProgress(f);
        enableMergePathsForKitKatAndAbove(typedArrayObtainStyledAttributes.getBoolean(7, false));
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            addValueCallback(new KeyPath(TableChange.IS_INITIAL_PREFIX), (KeyPath) LottieProperty.COLOR_FILTER, new LottieValueCallback(new SimpleColorFilter(ActivityCompat.getColorStateList(typedArrayObtainStyledAttributes.getResourceId(5, -1), getContext()).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            int i2 = typedArrayObtainStyledAttributes.getInt(15, 0);
            if (i2 >= RenderMode.values().length) {
                i2 = 0;
            }
            setRenderMode(RenderMode.values()[i2]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            if (i3 >= RenderMode.values().length) {
                i3 = 0;
            }
            setAsyncUpdates(AsyncUpdates.values()[i3]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(10, false));
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(20, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof LottieDrawable) && ((LottieDrawable) drawable).getRenderMode() == RenderMode.SOFTWARE) {
            this.lottieDrawable.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.lottieDrawable;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public boolean isAnimating() {
        LottieValueAnimator lottieValueAnimator = this.lottieDrawable.animator;
        if (lottieValueAnimator == null) {
            return false;
        }
        return lottieValueAnimator.running;
    }

    public boolean isFeatureFlagEnabled(LottieFeatureFlag lottieFeatureFlag) {
        return this.lottieDrawable.lottieFeatureFlags.enabledFlags.contains(lottieFeatureFlag);
    }

    public boolean isMergePathsEnabledForKitKatAndAbove() {
        return this.lottieDrawable.lottieFeatureFlags.enabledFlags.contains(LottieFeatureFlag.MergePathsApi19);
    }

    @Deprecated
    public void loop(boolean z) {
        this.lottieDrawable.setRepeatCount(z ? -1 : 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.autoPlay) {
            return;
        }
        this.lottieDrawable.playAnimation();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.animationName = savedState.animationName;
        Set set = this.userActionsTaken;
        UserActionTaken userActionTaken = UserActionTaken.SET_ANIMATION;
        if (!set.contains(userActionTaken) && !TextUtils.isEmpty(this.animationName)) {
            setAnimation(this.animationName);
        }
        this.animationResId = savedState.animationResId;
        if (!this.userActionsTaken.contains(userActionTaken) && (i = this.animationResId) != 0) {
            setAnimation(i);
        }
        if (!this.userActionsTaken.contains(UserActionTaken.SET_PROGRESS)) {
            this.lottieDrawable.setProgress(savedState.progress);
        }
        if (!this.userActionsTaken.contains(UserActionTaken.PLAY_OPTION) && savedState.isAnimating) {
            playAnimation();
        }
        if (!this.userActionsTaken.contains(UserActionTaken.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.imageAssetsFolder);
        }
        if (!this.userActionsTaken.contains(UserActionTaken.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.repeatMode);
        }
        if (this.userActionsTaken.contains(UserActionTaken.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.repeatCount);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.animationName = this.animationName;
        savedState.animationResId = this.animationResId;
        savedState.progress = this.lottieDrawable.getProgress();
        LottieDrawable lottieDrawable = this.lottieDrawable;
        if (lottieDrawable.isVisible()) {
            z = lottieDrawable.animator.running;
        } else {
            LottieDrawable.OnVisibleAction onVisibleAction = lottieDrawable.onVisibleAction;
            z = onVisibleAction == LottieDrawable.OnVisibleAction.PLAY || onVisibleAction == LottieDrawable.OnVisibleAction.RESUME;
        }
        savedState.isAnimating = z;
        savedState.imageAssetsFolder = this.lottieDrawable.getImageAssetsFolder();
        savedState.repeatMode = this.lottieDrawable.getRepeatMode();
        savedState.repeatCount = this.lottieDrawable.getRepeatCount();
        return savedState;
    }

    public void pauseAnimation() {
        this.autoPlay = false;
        this.lottieDrawable.pauseAnimation();
    }

    public void playAnimation() {
        this.userActionsTaken.add(UserActionTaken.PLAY_OPTION);
        this.lottieDrawable.playAnimation();
    }

    public void removeAllAnimatorListeners() {
        this.lottieDrawable.animator.removeAllListeners();
    }

    public void removeAllLottieOnCompositionLoadedListener() {
        this.lottieOnCompositionLoadedListeners.clear();
    }

    public void removeAllUpdateListeners() {
        LottieDrawable lottieDrawable = this.lottieDrawable;
        lottieDrawable.animator.removeAllUpdateListeners();
        lottieDrawable.animator.addUpdateListener(lottieDrawable.progressUpdateListener);
    }

    public void removeAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.removeAnimatorListener(animatorListener);
    }

    public void removeAnimatorPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.lottieDrawable.animator.removePauseListener(animatorPauseListener);
    }

    public boolean removeLottieOnCompositionLoadedListener(LottieOnCompositionLoadedListener lottieOnCompositionLoadedListener) {
        return this.lottieOnCompositionLoadedListeners.remove(lottieOnCompositionLoadedListener);
    }

    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.lottieDrawable.animator.removeUpdateListener(animatorUpdateListener);
    }

    public List<KeyPath> resolveKeyPath(KeyPath keyPath) {
        return this.lottieDrawable.resolveKeyPath(keyPath);
    }

    public void resumeAnimation() {
        this.userActionsTaken.add(UserActionTaken.PLAY_OPTION);
        this.lottieDrawable.resumeAnimation();
    }

    public void reverseAnimationSpeed() {
        LottieValueAnimator lottieValueAnimator = this.lottieDrawable.animator;
        lottieValueAnimator.setSpeed(-lottieValueAnimator.getSpeed());
    }

    public void setAnimation(String str) {
        LottieTask lottieTaskCache;
        this.animationName = str;
        this.animationResId = 0;
        int i = 1;
        if (isInEditMode()) {
            Looper mainLooper = getContext().getMainLooper();
            LottieAnimationView$$ExternalSyntheticLambda0 lottieAnimationView$$ExternalSyntheticLambda0 = new LottieAnimationView$$ExternalSyntheticLambda0();
            lottieAnimationView$$ExternalSyntheticLambda0.f$0 = this;
            lottieAnimationView$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            lottieTaskCache = new LottieTask(mainLooper, lottieAnimationView$$ExternalSyntheticLambda0, true);
        } else if (this.cacheComposition) {
            Context context = getContext();
            Map map = LottieCompositionFactory.taskCache;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("asset_", str);
            Looper mainLooper2 = context.getMainLooper();
            Context applicationContext = context.getApplicationContext();
            LottieCompositionFactory$$ExternalSyntheticLambda2 lottieCompositionFactory$$ExternalSyntheticLambda2 = new LottieCompositionFactory$$ExternalSyntheticLambda2(i);
            lottieCompositionFactory$$ExternalSyntheticLambda2.f$0 = applicationContext;
            lottieCompositionFactory$$ExternalSyntheticLambda2.f$1 = str;
            lottieCompositionFactory$$ExternalSyntheticLambda2.f$2 = strM;
            VarHandle.storeStoreFence();
            lottieTaskCache = LottieCompositionFactory.cache(mainLooper2, strM, lottieCompositionFactory$$ExternalSyntheticLambda2, null);
        } else {
            Context context2 = getContext();
            Map map2 = LottieCompositionFactory.taskCache;
            Looper mainLooper3 = context2.getMainLooper();
            Context applicationContext2 = context2.getApplicationContext();
            LottieCompositionFactory$$ExternalSyntheticLambda2 lottieCompositionFactory$$ExternalSyntheticLambda22 = new LottieCompositionFactory$$ExternalSyntheticLambda2(i);
            lottieCompositionFactory$$ExternalSyntheticLambda22.f$0 = applicationContext2;
            lottieCompositionFactory$$ExternalSyntheticLambda22.f$1 = str;
            lottieCompositionFactory$$ExternalSyntheticLambda22.f$2 = null;
            VarHandle.storeStoreFence();
            lottieTaskCache = LottieCompositionFactory.cache(mainLooper3, null, lottieCompositionFactory$$ExternalSyntheticLambda22, null);
        }
        setCompositionTask(lottieTaskCache);
    }

    public void setAnimationFromJson(String str, String str2) {
        setAnimation(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setAnimationFromUrl(String str) {
        LottieTask lottieTaskCache;
        int i = 0;
        if (this.cacheComposition) {
            Context context = getContext();
            Map map = LottieCompositionFactory.taskCache;
            Looper mainLooper = context.getMainLooper();
            String strM = FileProvider$$ExternalSyntheticOutline0.m("url_", str);
            LottieCompositionFactory$$ExternalSyntheticLambda2 lottieCompositionFactory$$ExternalSyntheticLambda2 = new LottieCompositionFactory$$ExternalSyntheticLambda2(i);
            lottieCompositionFactory$$ExternalSyntheticLambda2.f$0 = context;
            lottieCompositionFactory$$ExternalSyntheticLambda2.f$1 = str;
            lottieCompositionFactory$$ExternalSyntheticLambda2.f$2 = strM;
            VarHandle.storeStoreFence();
            lottieTaskCache = LottieCompositionFactory.cache(mainLooper, strM, lottieCompositionFactory$$ExternalSyntheticLambda2, null);
        } else {
            Context context2 = getContext();
            Map map2 = LottieCompositionFactory.taskCache;
            Looper mainLooper2 = context2.getMainLooper();
            LottieCompositionFactory$$ExternalSyntheticLambda2 lottieCompositionFactory$$ExternalSyntheticLambda22 = new LottieCompositionFactory$$ExternalSyntheticLambda2(i);
            lottieCompositionFactory$$ExternalSyntheticLambda22.f$0 = context2;
            lottieCompositionFactory$$ExternalSyntheticLambda22.f$1 = str;
            lottieCompositionFactory$$ExternalSyntheticLambda22.f$2 = null;
            VarHandle.storeStoreFence();
            lottieTaskCache = LottieCompositionFactory.cache(mainLooper2, null, lottieCompositionFactory$$ExternalSyntheticLambda22, null);
        }
        setCompositionTask(lottieTaskCache);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.lottieDrawable.setApplyingOpacityToLayersEnabled(z);
    }

    public void setAsyncUpdates(AsyncUpdates asyncUpdates) {
        this.lottieDrawable.setAsyncUpdates(asyncUpdates);
    }

    public void setCacheComposition(boolean z) {
        this.cacheComposition = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        this.lottieDrawable.setClipTextToBoundingBox(z);
    }

    public void setClipToCompositionBounds(boolean z) {
        this.lottieDrawable.setClipToCompositionBounds(z);
    }

    public void setComposition(LottieComposition lottieComposition) {
        this.lottieDrawable.setCallback(this);
        this.ignoreUnschedule = true;
        boolean composition = this.lottieDrawable.setComposition(lottieComposition);
        if (this.autoPlay) {
            this.lottieDrawable.playAnimation();
        }
        this.ignoreUnschedule = false;
        if (getDrawable() != this.lottieDrawable || composition) {
            if (!composition) {
                boolean zIsAnimating = isAnimating();
                setImageDrawable(null);
                setImageDrawable(this.lottieDrawable);
                if (zIsAnimating) {
                    this.lottieDrawable.resumeAnimation();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it = ((HashSet) this.lottieOnCompositionLoadedListeners).iterator();
            while (it.hasNext()) {
                ((LottieOnCompositionLoadedListener) it.next()).onCompositionLoaded(lottieComposition);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.lottieDrawable.setDefaultFontFileExtension(str);
    }

    public void setFailureListener(LottieListener lottieListener) {
        this.failureListener = lottieListener;
    }

    public void setFallbackResource(int i) {
        this.fallbackResource = i;
    }

    public void setFontAssetDelegate(FontAssetDelegate fontAssetDelegate) {
        this.lottieDrawable.setFontAssetDelegate(fontAssetDelegate);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.lottieDrawable.setFontMap(map);
    }

    public void setFrame(int i) {
        this.lottieDrawable.setFrame(i);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.lottieDrawable.setIgnoreDisabledSystemAnimations(z);
    }

    public void setImageAssetDelegate(ImageAssetDelegate imageAssetDelegate) {
        this.lottieDrawable.setImageAssetDelegate(imageAssetDelegate);
    }

    public void setImageAssetsFolder(String str) {
        this.lottieDrawable.setImagesAssetsFolder(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.animationResId = 0;
        this.animationName = null;
        cancelLoaderTask();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.animationResId = 0;
        this.animationName = null;
        cancelLoaderTask();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        this.animationResId = 0;
        this.animationName = null;
        cancelLoaderTask();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.lottieDrawable.setMaintainOriginalImageBounds(z);
    }

    public void setMaxFrame(int i) {
        this.lottieDrawable.setMaxFrame(i);
    }

    public void setMaxProgress(float f) {
        this.lottieDrawable.setMaxProgress(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.lottieDrawable.setMinAndMaxFrame(str);
    }

    public void setMinAndMaxProgress(float f, float f2) {
        this.lottieDrawable.setMinAndMaxProgress(f, f2);
    }

    public void setMinFrame(int i) {
        this.lottieDrawable.setMinFrame(i);
    }

    public void setMinProgress(float f) {
        this.lottieDrawable.setMinProgress(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.lottieDrawable.setOutlineMasksAndMattes(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.lottieDrawable.setPerformanceTrackingEnabled(z);
    }

    public void setProgress(float f) {
        this.userActionsTaken.add(UserActionTaken.SET_PROGRESS);
        this.lottieDrawable.setProgress(f);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.lottieDrawable.setRenderMode(renderMode);
    }

    public void setRepeatCount(int i) {
        this.userActionsTaken.add(UserActionTaken.SET_REPEAT_COUNT);
        this.lottieDrawable.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.userActionsTaken.add(UserActionTaken.SET_REPEAT_MODE);
        this.lottieDrawable.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.lottieDrawable.setSafeMode(z);
    }

    public void setSpeed(float f) {
        this.lottieDrawable.setSpeed(f);
    }

    public void setTextDelegate(TextDelegate textDelegate) {
        this.lottieDrawable.setTextDelegate(textDelegate);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.lottieDrawable.setUseCompositionFrameRate(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void unscheduleDrawable(android.graphics.drawable.Drawable r4) {
        /*
            r3 = this;
            boolean r0 = r3.ignoreUnschedule
            r1 = 0
            if (r0 != 0) goto L17
            com.airbnb.lottie.LottieDrawable r2 = r3.lottieDrawable
            if (r4 != r2) goto L17
            com.airbnb.lottie.utils.LottieValueAnimator r2 = r2.animator
            if (r2 != 0) goto Lf
            r2 = r1
            goto L11
        Lf:
            boolean r2 = r2.running
        L11:
            if (r2 == 0) goto L17
            r3.pauseAnimation()
            goto L2c
        L17:
            if (r0 != 0) goto L2c
            boolean r0 = r4 instanceof com.airbnb.lottie.LottieDrawable
            if (r0 == 0) goto L2c
            r0 = r4
            com.airbnb.lottie.LottieDrawable r0 = (com.airbnb.lottie.LottieDrawable) r0
            com.airbnb.lottie.utils.LottieValueAnimator r2 = r0.animator
            if (r2 != 0) goto L25
            goto L27
        L25:
            boolean r1 = r2.running
        L27:
            if (r1 == 0) goto L2c
            r0.pauseAnimation()
        L2c:
            super.unscheduleDrawable(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieAnimationView.unscheduleDrawable(android.graphics.drawable.Drawable):void");
    }

    public Bitmap updateBitmap(String str, Bitmap bitmap) {
        return this.lottieDrawable.updateBitmap(str, bitmap);
    }

    public void setMaxFrame(String str) {
        this.lottieDrawable.setMaxFrame(str);
    }

    public void setMinAndMaxFrame(String str, String str2, boolean z) {
        this.lottieDrawable.setMinAndMaxFrame(str, str2, z);
    }

    public void setMinFrame(String str) {
        this.lottieDrawable.setMinFrame(str);
    }

    public void setMinAndMaxFrame(int i, int i2) {
        this.lottieDrawable.setMinAndMaxFrame(i, i2);
    }

    public <T> void addValueCallback(KeyPath keyPath, T t, LottieValueCallback lottieValueCallback) {
        this.lottieDrawable.addValueCallback(keyPath, t, lottieValueCallback);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setAnimationFromJson(str, null);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.loadedListener = new WeakFailureListener(this, 1);
        this.wrappedFailureListener = new WeakFailureListener(this, 0);
        this.fallbackResource = 0;
        this.lottieDrawable = new LottieDrawable();
        this.ignoreUnschedule = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.userActionsTaken = new HashSet();
        this.lottieOnCompositionLoadedListeners = new HashSet();
        init(attributeSet, R.attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.loadedListener = new WeakFailureListener(this, 1);
        this.wrappedFailureListener = new WeakFailureListener(this, 0);
        this.fallbackResource = 0;
        this.lottieDrawable = new LottieDrawable();
        this.ignoreUnschedule = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.userActionsTaken = new HashSet();
        this.lottieOnCompositionLoadedListeners = new HashSet();
        init(attributeSet, i);
    }

    public void setAnimationFromUrl(String str, String str2) {
        Context context = getContext();
        Map map = LottieCompositionFactory.taskCache;
        Looper mainLooper = context.getMainLooper();
        LottieCompositionFactory$$ExternalSyntheticLambda2 lottieCompositionFactory$$ExternalSyntheticLambda2 = new LottieCompositionFactory$$ExternalSyntheticLambda2(0);
        lottieCompositionFactory$$ExternalSyntheticLambda2.f$0 = context;
        lottieCompositionFactory$$ExternalSyntheticLambda2.f$1 = str;
        lottieCompositionFactory$$ExternalSyntheticLambda2.f$2 = str2;
        VarHandle.storeStoreFence();
        setCompositionTask(LottieCompositionFactory.cache(mainLooper, str2, lottieCompositionFactory$$ExternalSyntheticLambda2, null));
    }

    public void setAnimation(int i) {
        LottieTask lottieTaskFromRawRes;
        this.animationResId = i;
        this.animationName = null;
        if (isInEditMode()) {
            Looper mainLooper = getContext().getMainLooper();
            LottieAnimationView$$ExternalSyntheticLambda2 lottieAnimationView$$ExternalSyntheticLambda2 = new LottieAnimationView$$ExternalSyntheticLambda2();
            lottieAnimationView$$ExternalSyntheticLambda2.f$0 = this;
            lottieAnimationView$$ExternalSyntheticLambda2.f$1 = i;
            VarHandle.storeStoreFence();
            lottieTaskFromRawRes = new LottieTask(mainLooper, lottieAnimationView$$ExternalSyntheticLambda2, true);
        } else {
            lottieTaskFromRawRes = this.cacheComposition ? LottieCompositionFactory.fromRawRes(i, getContext()) : LottieCompositionFactory.fromRawRes(getContext(), i, null);
        }
        setCompositionTask(lottieTaskFromRawRes);
    }

    public void setAnimation(InputStream inputStream, String str) {
        Context context = getContext();
        Map map = LottieCompositionFactory.taskCache;
        Looper mainLooper = context.getMainLooper();
        LottieCompositionFactory$$ExternalSyntheticLambda3 lottieCompositionFactory$$ExternalSyntheticLambda3 = new LottieCompositionFactory$$ExternalSyntheticLambda3(0);
        lottieCompositionFactory$$ExternalSyntheticLambda3.f$0 = inputStream;
        lottieCompositionFactory$$ExternalSyntheticLambda3.f$1 = str;
        VarHandle.storeStoreFence();
        LottieCompositionFactory$$ExternalSyntheticLambda1 lottieCompositionFactory$$ExternalSyntheticLambda1 = new LottieCompositionFactory$$ExternalSyntheticLambda1(1);
        lottieCompositionFactory$$ExternalSyntheticLambda1.f$0 = inputStream;
        VarHandle.storeStoreFence();
        setCompositionTask(LottieCompositionFactory.cache(mainLooper, str, lottieCompositionFactory$$ExternalSyntheticLambda3, lottieCompositionFactory$$ExternalSyntheticLambda1));
    }

    public void setAnimation(ZipInputStream zipInputStream, String str) {
        Context context = getContext();
        Map map = LottieCompositionFactory.taskCache;
        Looper mainLooper = context != null ? context.getMainLooper() : Looper.getMainLooper();
        LottieCompositionFactory$$ExternalSyntheticLambda2 lottieCompositionFactory$$ExternalSyntheticLambda2 = new LottieCompositionFactory$$ExternalSyntheticLambda2(2);
        lottieCompositionFactory$$ExternalSyntheticLambda2.f$0 = context;
        lottieCompositionFactory$$ExternalSyntheticLambda2.f$2 = zipInputStream;
        lottieCompositionFactory$$ExternalSyntheticLambda2.f$1 = str;
        VarHandle.storeStoreFence();
        LottieCompositionFactory$$ExternalSyntheticLambda1 lottieCompositionFactory$$ExternalSyntheticLambda1 = new LottieCompositionFactory$$ExternalSyntheticLambda1(0);
        lottieCompositionFactory$$ExternalSyntheticLambda1.f$0 = zipInputStream;
        VarHandle.storeStoreFence();
        setCompositionTask(LottieCompositionFactory.cache(mainLooper, str, lottieCompositionFactory$$ExternalSyntheticLambda2, lottieCompositionFactory$$ExternalSyntheticLambda1));
    }
}
