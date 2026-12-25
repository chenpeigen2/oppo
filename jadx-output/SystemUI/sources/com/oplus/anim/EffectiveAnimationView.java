package com.oplus.anim;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.ActivityCompat;
import com.android.systemui.R;
import com.android.systemui.log.table.TableChange;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.KeyPath;
import com.oplus.anim.utils.Logger;
import com.oplus.anim.utils.Utils;
import com.oplus.anim.value.EffectiveValueCallback;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;
import com.oplus.tingle.ipc.SlaveBinder$$ExternalSyntheticBUOutline0;
import java.io.ByteArrayInputStream;
import java.io.InterruptedIOException;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLException;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class EffectiveAnimationView extends AppCompatImageView {
    public final EffectiveAnimationListener DEFAULT_FAILURE_LISTENER;
    public String animationName;
    public int animationResId;
    public boolean autoPlay;
    public boolean cacheComposition;
    public EffectiveAnimationComposition composition;
    public EffectiveAnimationTask compositionTask;
    public String createCallers;
    public final EffectiveAnimationDrawable effectiveDrawable;
    public final Set effectiveOnCompositionLoadedListeners;
    public EffectiveAnimationListener failureListener;
    public int fallbackResource;
    public boolean ignoreUnschedule;
    public final EffectiveAnimationListener loadedListener;
    public final Set userActionsTaken;
    public final AnonymousClass1 wrappedFailureListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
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
        /* renamed from: com.oplus.anim.EffectiveAnimationView$SavedState$1, reason: invalid class name */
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
    /* loaded from: classes4.dex */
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

    public static void $r8$lambda$AYd7lVGNBdBgFHKRNPz6a41o15I(EffectiveAnimationView effectiveAnimationView, Throwable th) {
        Utils.AnonymousClass1 anonymousClass1 = Utils.threadLocalPathMeasure;
        if ((th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException)) {
            Logger.warning("Unable to load composition.", th);
            return;
        }
        Log.d("EffectiveAnimationView", "Unable to parse composition callers:" + effectiveAnimationView.createCallers);
        SlaveBinder$$ExternalSyntheticBUOutline0.m("Unable to parse composition", th);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.oplus.anim.EffectiveAnimationView$1] */
    public EffectiveAnimationView(Context context) {
        super(context);
        this.createCallers = "";
        EffectiveAnimationView$$ExternalSyntheticLambda0 effectiveAnimationView$$ExternalSyntheticLambda0 = new EffectiveAnimationView$$ExternalSyntheticLambda0(0);
        effectiveAnimationView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.DEFAULT_FAILURE_LISTENER = effectiveAnimationView$$ExternalSyntheticLambda0;
        EffectiveAnimationView$$ExternalSyntheticLambda0 effectiveAnimationView$$ExternalSyntheticLambda02 = new EffectiveAnimationView$$ExternalSyntheticLambda0(1);
        effectiveAnimationView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.loadedListener = effectiveAnimationView$$ExternalSyntheticLambda02;
        this.wrappedFailureListener = new EffectiveAnimationListener() { // from class: com.oplus.anim.EffectiveAnimationView.1
            @Override // com.oplus.anim.EffectiveAnimationListener
            public final void onResult(Object obj) {
                Throwable th = (Throwable) obj;
                EffectiveAnimationView effectiveAnimationView = EffectiveAnimationView.this;
                int i = effectiveAnimationView.fallbackResource;
                if (i != 0) {
                    effectiveAnimationView.setImageResource(i);
                }
                EffectiveAnimationListener effectiveAnimationListener = effectiveAnimationView.failureListener;
                if (effectiveAnimationListener == null) {
                    effectiveAnimationListener = effectiveAnimationView.DEFAULT_FAILURE_LISTENER;
                }
                effectiveAnimationListener.onResult(th);
            }
        };
        this.fallbackResource = 0;
        this.effectiveDrawable = new EffectiveAnimationDrawable();
        this.ignoreUnschedule = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.userActionsTaken = new HashSet();
        this.effectiveOnCompositionLoadedListeners = new HashSet();
        init$1(null, R.attr.effectiveAnimationViewStyle);
    }

    private void setCompositionTask(EffectiveAnimationTask effectiveAnimationTask) {
        this.userActionsTaken.add(UserActionTaken.SET_ANIMATION);
        this.composition = null;
        this.effectiveDrawable.clearComposition();
        cancelLoaderTask$1();
        effectiveAnimationTask.addListener(this.loadedListener);
        effectiveAnimationTask.addFailureListener(this.wrappedFailureListener);
        this.compositionTask = effectiveAnimationTask;
    }

    public final void cancelAnimation() {
        this.userActionsTaken.add(UserActionTaken.PLAY_OPTION);
        EffectiveAnimationDrawable effectiveAnimationDrawable = this.effectiveDrawable;
        effectiveAnimationDrawable.lazyCompositionTasks.clear();
        effectiveAnimationDrawable.animator.cancel();
        if (effectiveAnimationDrawable.isVisible()) {
            return;
        }
        effectiveAnimationDrawable.onVisibleAction = EffectiveAnimationDrawable.OnVisibleAction.NONE;
    }

    public final void cancelLoaderTask$1() {
        EffectiveAnimationTask effectiveAnimationTask = this.compositionTask;
        if (effectiveAnimationTask != null) {
            EffectiveAnimationListener effectiveAnimationListener = this.loadedListener;
            synchronized (effectiveAnimationTask) {
                effectiveAnimationTask.successListeners.remove(effectiveAnimationListener);
            }
            EffectiveAnimationTask effectiveAnimationTask2 = this.compositionTask;
            AnonymousClass1 anonymousClass1 = this.wrappedFailureListener;
            synchronized (effectiveAnimationTask2) {
                effectiveAnimationTask2.failureListeners.remove(anonymousClass1);
            }
        }
    }

    public boolean getClipToCompositionBounds() {
        return this.effectiveDrawable.getClipToCompositionBounds();
    }

    public EffectiveAnimationComposition getComposition() {
        return this.composition;
    }

    public long getDuration() {
        EffectiveAnimationComposition effectiveAnimationComposition = this.composition;
        if (effectiveAnimationComposition != null) {
            return (long) effectiveAnimationComposition.getDuration();
        }
        return 0L;
    }

    public int getFrame() {
        return this.effectiveDrawable.getFrame();
    }

    public String getImageAssetsFolder() {
        return this.effectiveDrawable.getImageAssetsFolder();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.effectiveDrawable.getMaintainOriginalImageBounds();
    }

    public float getMaxFrame() {
        return this.effectiveDrawable.getMaxFrame();
    }

    public float getMinFrame() {
        return this.effectiveDrawable.getMinFrame();
    }

    public PerformanceTracker getPerformanceTracker() {
        return this.effectiveDrawable.getPerformanceTracker();
    }

    public float getProgress() {
        return this.effectiveDrawable.getProgress();
    }

    public RenderMode getRenderMode() {
        return this.effectiveDrawable.getRenderMode();
    }

    public int getRepeatCount() {
        return this.effectiveDrawable.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.effectiveDrawable.getRepeatMode();
    }

    public float getSpeed() {
        return this.effectiveDrawable.getSpeed();
    }

    public final void init$1(AttributeSet attributeSet, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.EffectiveAnimationView, i, 0);
        this.cacheComposition = typedArrayObtainStyledAttributes.getBoolean(1, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(12);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(7);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(17);
        if (zHasValue && zHasValue2) {
            Path$$ExternalSyntheticBUOutline0.m("anim_rawRes and anim_fileName cannot be used at the same time. Please use only one at once.");
            return;
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(12, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(7);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(17)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(6, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
            this.autoPlay = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(10, false)) {
            this.effectiveDrawable.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(15, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(14, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(16)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(16, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(2, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(4));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(9));
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(11);
        float f = typedArrayObtainStyledAttributes.getFloat(11, 0.0f);
        if (zHasValue4) {
            this.userActionsTaken.add(UserActionTaken.SET_PROGRESS);
        }
        this.effectiveDrawable.setProgress(f);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(5, false);
        EffectiveAnimationDrawable effectiveAnimationDrawable = this.effectiveDrawable;
        if (effectiveAnimationDrawable.enableMergePaths != z) {
            effectiveAnimationDrawable.enableMergePaths = z;
            if (effectiveAnimationDrawable.composition != null) {
                effectiveAnimationDrawable.buildCompositionLayer();
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.effectiveDrawable.addValueCallback(new KeyPath(TableChange.IS_INITIAL_PREFIX), EffectiveAnimationProperty.COLOR_FILTER, new EffectiveValueCallback(new SimpleColorFilter(ActivityCompat.getColorStateList(typedArrayObtainStyledAttributes.getResourceId(3, -1), getContext()).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            int i2 = typedArrayObtainStyledAttributes.getInt(13, 0);
            if (i2 >= RenderMode.values().length) {
                i2 = 0;
            }
            setRenderMode(RenderMode.values()[i2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(8, false));
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(18, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        EffectiveAnimationDrawable effectiveAnimationDrawable2 = this.effectiveDrawable;
        Context context = getContext();
        Utils.AnonymousClass1 anonymousClass1 = Utils.threadLocalPathMeasure;
        effectiveAnimationDrawable2.setSystemAnimationsAreEnabled(Boolean.valueOf(Settings.Global.getFloat(context.getContentResolver(), VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE, 1.0f) != 0.0f));
        this.createCallers = Utils.getCallers();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof EffectiveAnimationDrawable) && ((EffectiveAnimationDrawable) drawable).getRenderMode() == RenderMode.SOFTWARE) {
            this.effectiveDrawable.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        EffectiveAnimationDrawable effectiveAnimationDrawable = this.effectiveDrawable;
        if (drawable2 == effectiveAnimationDrawable) {
            super.invalidateDrawable(effectiveAnimationDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.autoPlay) {
            return;
        }
        this.effectiveDrawable.playAnimation();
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
            this.effectiveDrawable.setProgress(savedState.progress);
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
        savedState.progress = this.effectiveDrawable.getProgress();
        EffectiveAnimationDrawable effectiveAnimationDrawable = this.effectiveDrawable;
        if (effectiveAnimationDrawable.isVisible()) {
            z = effectiveAnimationDrawable.animator.running;
        } else {
            EffectiveAnimationDrawable.OnVisibleAction onVisibleAction = effectiveAnimationDrawable.onVisibleAction;
            z = onVisibleAction == EffectiveAnimationDrawable.OnVisibleAction.PLAY || onVisibleAction == EffectiveAnimationDrawable.OnVisibleAction.RESUME;
        }
        savedState.isAnimating = z;
        savedState.imageAssetsFolder = this.effectiveDrawable.getImageAssetsFolder();
        savedState.repeatMode = this.effectiveDrawable.getRepeatMode();
        savedState.repeatCount = this.effectiveDrawable.getRepeatCount();
        return savedState;
    }

    public final void pauseAnimation() {
        this.autoPlay = false;
        this.effectiveDrawable.pauseAnimation();
    }

    public final void playAnimation() {
        this.userActionsTaken.add(UserActionTaken.PLAY_OPTION);
        this.effectiveDrawable.playAnimation();
    }

    public final void removeAllAnimatorListeners() {
        this.effectiveDrawable.animator.removeAllListeners();
    }

    public final void resumeAnimation() {
        this.userActionsTaken.add(UserActionTaken.PLAY_OPTION);
        this.effectiveDrawable.resumeAnimation();
    }

    public void setAnimation(int i) {
        EffectiveAnimationTask effectiveAnimationTaskCache;
        this.animationResId = i;
        this.animationName = null;
        if (isInEditMode()) {
            EffectiveAnimationView$$ExternalSyntheticLambda3 effectiveAnimationView$$ExternalSyntheticLambda3 = new EffectiveAnimationView$$ExternalSyntheticLambda3();
            effectiveAnimationView$$ExternalSyntheticLambda3.f$0 = this;
            effectiveAnimationView$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            effectiveAnimationTaskCache = new EffectiveAnimationTask(effectiveAnimationView$$ExternalSyntheticLambda3, true);
        } else if (this.cacheComposition) {
            Context context = getContext();
            String strRawResCacheKey = EffectiveCompositionFactory.rawResCacheKey(i, context);
            WeakReference weakReference = new WeakReference(context);
            Context applicationContext = context.getApplicationContext();
            EffectiveCompositionFactory$$ExternalSyntheticLambda2 effectiveCompositionFactory$$ExternalSyntheticLambda2 = new EffectiveCompositionFactory$$ExternalSyntheticLambda2();
            effectiveCompositionFactory$$ExternalSyntheticLambda2.f$0 = weakReference;
            effectiveCompositionFactory$$ExternalSyntheticLambda2.f$1 = applicationContext;
            effectiveCompositionFactory$$ExternalSyntheticLambda2.f$2 = i;
            effectiveCompositionFactory$$ExternalSyntheticLambda2.f$3 = strRawResCacheKey;
            VarHandle.storeStoreFence();
            effectiveAnimationTaskCache = EffectiveCompositionFactory.cache(strRawResCacheKey, effectiveCompositionFactory$$ExternalSyntheticLambda2);
        } else {
            Context context2 = getContext();
            Map map = EffectiveCompositionFactory.taskCache;
            WeakReference weakReference2 = new WeakReference(context2);
            Context applicationContext2 = context2.getApplicationContext();
            EffectiveCompositionFactory$$ExternalSyntheticLambda2 effectiveCompositionFactory$$ExternalSyntheticLambda22 = new EffectiveCompositionFactory$$ExternalSyntheticLambda2();
            effectiveCompositionFactory$$ExternalSyntheticLambda22.f$0 = weakReference2;
            effectiveCompositionFactory$$ExternalSyntheticLambda22.f$1 = applicationContext2;
            effectiveCompositionFactory$$ExternalSyntheticLambda22.f$2 = i;
            effectiveCompositionFactory$$ExternalSyntheticLambda22.f$3 = null;
            VarHandle.storeStoreFence();
            effectiveAnimationTaskCache = EffectiveCompositionFactory.cache(null, effectiveCompositionFactory$$ExternalSyntheticLambda22);
        }
        setCompositionTask(effectiveAnimationTaskCache);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        Map map = EffectiveCompositionFactory.taskCache;
        EffectiveCompositionFactory$$ExternalSyntheticLambda0 effectiveCompositionFactory$$ExternalSyntheticLambda0 = new EffectiveCompositionFactory$$ExternalSyntheticLambda0(0);
        effectiveCompositionFactory$$ExternalSyntheticLambda0.f$0 = byteArrayInputStream;
        VarHandle.storeStoreFence();
        setCompositionTask(EffectiveCompositionFactory.cache(null, effectiveCompositionFactory$$ExternalSyntheticLambda0));
    }

    public void setAnimationFromUrl(String str) {
        EffectiveAnimationTask effectiveAnimationTaskCache;
        int i = 0;
        if (this.cacheComposition) {
            Context context = getContext();
            Map map = EffectiveCompositionFactory.taskCache;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("url_", str);
            EffectiveCompositionFactory$$ExternalSyntheticLambda1 effectiveCompositionFactory$$ExternalSyntheticLambda1 = new EffectiveCompositionFactory$$ExternalSyntheticLambda1(i);
            effectiveCompositionFactory$$ExternalSyntheticLambda1.f$0 = context;
            effectiveCompositionFactory$$ExternalSyntheticLambda1.f$1 = str;
            effectiveCompositionFactory$$ExternalSyntheticLambda1.f$2 = strM;
            VarHandle.storeStoreFence();
            effectiveAnimationTaskCache = EffectiveCompositionFactory.cache(strM, effectiveCompositionFactory$$ExternalSyntheticLambda1);
        } else {
            Context context2 = getContext();
            Map map2 = EffectiveCompositionFactory.taskCache;
            EffectiveCompositionFactory$$ExternalSyntheticLambda1 effectiveCompositionFactory$$ExternalSyntheticLambda12 = new EffectiveCompositionFactory$$ExternalSyntheticLambda1(i);
            effectiveCompositionFactory$$ExternalSyntheticLambda12.f$0 = context2;
            effectiveCompositionFactory$$ExternalSyntheticLambda12.f$1 = str;
            effectiveCompositionFactory$$ExternalSyntheticLambda12.f$2 = null;
            VarHandle.storeStoreFence();
            effectiveAnimationTaskCache = EffectiveCompositionFactory.cache(null, effectiveCompositionFactory$$ExternalSyntheticLambda12);
        }
        setCompositionTask(effectiveAnimationTaskCache);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.effectiveDrawable.setApplyingOpacityToLayersEnabled(z);
    }

    public void setCacheComposition(boolean z) {
        this.cacheComposition = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        this.effectiveDrawable.setClipToCompositionBounds(z);
    }

    public void setComposition(EffectiveAnimationComposition effectiveAnimationComposition) {
        this.effectiveDrawable.setCallback(this);
        this.composition = effectiveAnimationComposition;
        this.ignoreUnschedule = true;
        boolean composition = this.effectiveDrawable.setComposition(effectiveAnimationComposition);
        this.ignoreUnschedule = false;
        Drawable drawable = getDrawable();
        EffectiveAnimationDrawable effectiveAnimationDrawable = this.effectiveDrawable;
        if (drawable != effectiveAnimationDrawable || composition) {
            if (!composition) {
                boolean zIsAnimating = effectiveAnimationDrawable.isAnimating();
                setImageDrawable(null);
                setImageDrawable(this.effectiveDrawable);
                if (zIsAnimating) {
                    this.effectiveDrawable.resumeAnimation();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it = ((HashSet) this.effectiveOnCompositionLoadedListeners).iterator();
            while (it.hasNext()) {
                ((EffectiveOnCompositionLoadedListener) it.next()).onCompositionLoaded();
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.effectiveDrawable.setDefaultFontFileExtension(str);
    }

    public void setFailureListener(EffectiveAnimationListener effectiveAnimationListener) {
        this.failureListener = effectiveAnimationListener;
    }

    public void setFallbackResource(int i) {
        this.fallbackResource = i;
    }

    public void setFontAssetDelegate(FontAssetDelegate fontAssetDelegate) {
        this.effectiveDrawable.setFontAssetDelegate(fontAssetDelegate);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.effectiveDrawable.setFontMap(map);
    }

    public void setFrame(int i) {
        this.effectiveDrawable.setFrame(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.effectiveDrawable.setIgnoreDisabledSystemAnimations(z);
    }

    public void setImageAssetDelegate(ImageAssetDelegate imageAssetDelegate) {
        this.effectiveDrawable.setImageAssetDelegate(imageAssetDelegate);
    }

    public void setImageAssetsFolder(String str) {
        this.effectiveDrawable.setImagesAssetsFolder(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        cancelLoaderTask$1();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        cancelLoaderTask$1();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        cancelLoaderTask$1();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.effectiveDrawable.setMaintainOriginalImageBounds(z);
    }

    public void setMaxFrame(int i) {
        this.effectiveDrawable.setMaxFrame(i);
    }

    public void setMaxProgress(float f) {
        this.effectiveDrawable.setMaxProgress(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.effectiveDrawable.setMinAndMaxFrame(str);
    }

    public void setMinFrame(int i) {
        this.effectiveDrawable.setMinFrame(i);
    }

    public void setMinProgress(float f) {
        this.effectiveDrawable.setMinProgress(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.effectiveDrawable.setOutlineMasksAndMattes(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.effectiveDrawable.setPerformanceTrackingEnabled(z);
    }

    public void setProgress(float f) {
        this.userActionsTaken.add(UserActionTaken.SET_PROGRESS);
        this.effectiveDrawable.setProgress(f);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.effectiveDrawable.setRenderMode(renderMode);
    }

    public void setRepeatCount(int i) {
        this.userActionsTaken.add(UserActionTaken.SET_REPEAT_COUNT);
        this.effectiveDrawable.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.userActionsTaken.add(UserActionTaken.SET_REPEAT_MODE);
        this.effectiveDrawable.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.effectiveDrawable.setSafeMode(z);
    }

    public void setSpeed(float f) {
        this.effectiveDrawable.setSpeed(f);
    }

    public void setTextDelegate(TextDelegate textDelegate) {
        this.effectiveDrawable.setTextDelegate(textDelegate);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.effectiveDrawable.setUseCompositionFrameRate(z);
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        EffectiveAnimationDrawable effectiveAnimationDrawable;
        if (!this.ignoreUnschedule && drawable == (effectiveAnimationDrawable = this.effectiveDrawable) && effectiveAnimationDrawable.isAnimating()) {
            pauseAnimation();
        } else if (!this.ignoreUnschedule && (drawable instanceof EffectiveAnimationDrawable)) {
            EffectiveAnimationDrawable effectiveAnimationDrawable2 = (EffectiveAnimationDrawable) drawable;
            if (effectiveAnimationDrawable2.isAnimating()) {
                effectiveAnimationDrawable2.pauseAnimation();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.effectiveDrawable.setMaxFrame(str);
    }

    public final void setMinAndMaxFrame(int i, int i2) {
        this.effectiveDrawable.setMinAndMaxFrame(i, i2);
    }

    public void setMinFrame(String str) {
        this.effectiveDrawable.setMinFrame(str);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.oplus.anim.EffectiveAnimationView$1] */
    public EffectiveAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.createCallers = "";
        EffectiveAnimationView$$ExternalSyntheticLambda0 effectiveAnimationView$$ExternalSyntheticLambda0 = new EffectiveAnimationView$$ExternalSyntheticLambda0(0);
        effectiveAnimationView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.DEFAULT_FAILURE_LISTENER = effectiveAnimationView$$ExternalSyntheticLambda0;
        EffectiveAnimationView$$ExternalSyntheticLambda0 effectiveAnimationView$$ExternalSyntheticLambda02 = new EffectiveAnimationView$$ExternalSyntheticLambda0(1);
        effectiveAnimationView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.loadedListener = effectiveAnimationView$$ExternalSyntheticLambda02;
        this.wrappedFailureListener = new EffectiveAnimationListener() { // from class: com.oplus.anim.EffectiveAnimationView.1
            @Override // com.oplus.anim.EffectiveAnimationListener
            public final void onResult(Object obj) {
                Throwable th = (Throwable) obj;
                EffectiveAnimationView effectiveAnimationView = EffectiveAnimationView.this;
                int i = effectiveAnimationView.fallbackResource;
                if (i != 0) {
                    effectiveAnimationView.setImageResource(i);
                }
                EffectiveAnimationListener effectiveAnimationListener = effectiveAnimationView.failureListener;
                if (effectiveAnimationListener == null) {
                    effectiveAnimationListener = effectiveAnimationView.DEFAULT_FAILURE_LISTENER;
                }
                effectiveAnimationListener.onResult(th);
            }
        };
        this.fallbackResource = 0;
        this.effectiveDrawable = new EffectiveAnimationDrawable();
        this.ignoreUnschedule = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.userActionsTaken = new HashSet();
        this.effectiveOnCompositionLoadedListeners = new HashSet();
        init$1(attributeSet, R.attr.effectiveAnimationViewStyle);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.oplus.anim.EffectiveAnimationView$1] */
    public EffectiveAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.createCallers = "";
        EffectiveAnimationView$$ExternalSyntheticLambda0 effectiveAnimationView$$ExternalSyntheticLambda0 = new EffectiveAnimationView$$ExternalSyntheticLambda0(0);
        effectiveAnimationView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.DEFAULT_FAILURE_LISTENER = effectiveAnimationView$$ExternalSyntheticLambda0;
        EffectiveAnimationView$$ExternalSyntheticLambda0 effectiveAnimationView$$ExternalSyntheticLambda02 = new EffectiveAnimationView$$ExternalSyntheticLambda0(1);
        effectiveAnimationView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.loadedListener = effectiveAnimationView$$ExternalSyntheticLambda02;
        this.wrappedFailureListener = new EffectiveAnimationListener() { // from class: com.oplus.anim.EffectiveAnimationView.1
            @Override // com.oplus.anim.EffectiveAnimationListener
            public final void onResult(Object obj) {
                Throwable th = (Throwable) obj;
                EffectiveAnimationView effectiveAnimationView = EffectiveAnimationView.this;
                int i2 = effectiveAnimationView.fallbackResource;
                if (i2 != 0) {
                    effectiveAnimationView.setImageResource(i2);
                }
                EffectiveAnimationListener effectiveAnimationListener = effectiveAnimationView.failureListener;
                if (effectiveAnimationListener == null) {
                    effectiveAnimationListener = effectiveAnimationView.DEFAULT_FAILURE_LISTENER;
                }
                effectiveAnimationListener.onResult(th);
            }
        };
        this.fallbackResource = 0;
        this.effectiveDrawable = new EffectiveAnimationDrawable();
        this.ignoreUnschedule = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.userActionsTaken = new HashSet();
        this.effectiveOnCompositionLoadedListeners = new HashSet();
        init$1(attributeSet, i);
    }

    public void setAnimation(String str) {
        EffectiveAnimationTask effectiveAnimationTaskCache;
        this.animationName = str;
        this.animationResId = 0;
        int i = 1;
        if (isInEditMode()) {
            EffectiveAnimationView$$ExternalSyntheticLambda2 effectiveAnimationView$$ExternalSyntheticLambda2 = new EffectiveAnimationView$$ExternalSyntheticLambda2();
            effectiveAnimationView$$ExternalSyntheticLambda2.f$0 = this;
            effectiveAnimationView$$ExternalSyntheticLambda2.f$1 = str;
            VarHandle.storeStoreFence();
            effectiveAnimationTaskCache = new EffectiveAnimationTask(effectiveAnimationView$$ExternalSyntheticLambda2, true);
        } else if (this.cacheComposition) {
            Context context = getContext();
            Map map = EffectiveCompositionFactory.taskCache;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("asset_", str);
            Context applicationContext = context.getApplicationContext();
            EffectiveCompositionFactory$$ExternalSyntheticLambda1 effectiveCompositionFactory$$ExternalSyntheticLambda1 = new EffectiveCompositionFactory$$ExternalSyntheticLambda1(i);
            effectiveCompositionFactory$$ExternalSyntheticLambda1.f$0 = applicationContext;
            effectiveCompositionFactory$$ExternalSyntheticLambda1.f$1 = str;
            effectiveCompositionFactory$$ExternalSyntheticLambda1.f$2 = strM;
            VarHandle.storeStoreFence();
            effectiveAnimationTaskCache = EffectiveCompositionFactory.cache(strM, effectiveCompositionFactory$$ExternalSyntheticLambda1);
        } else {
            Context context2 = getContext();
            Map map2 = EffectiveCompositionFactory.taskCache;
            Context applicationContext2 = context2.getApplicationContext();
            EffectiveCompositionFactory$$ExternalSyntheticLambda1 effectiveCompositionFactory$$ExternalSyntheticLambda12 = new EffectiveCompositionFactory$$ExternalSyntheticLambda1(i);
            effectiveCompositionFactory$$ExternalSyntheticLambda12.f$0 = applicationContext2;
            effectiveCompositionFactory$$ExternalSyntheticLambda12.f$1 = str;
            effectiveCompositionFactory$$ExternalSyntheticLambda12.f$2 = null;
            VarHandle.storeStoreFence();
            effectiveAnimationTaskCache = EffectiveCompositionFactory.cache(null, effectiveCompositionFactory$$ExternalSyntheticLambda12);
        }
        setCompositionTask(effectiveAnimationTaskCache);
    }
}
