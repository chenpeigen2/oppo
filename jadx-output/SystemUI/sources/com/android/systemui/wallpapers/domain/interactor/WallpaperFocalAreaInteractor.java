package com.android.systemui.wallpapers.domain.interactor;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.domain.interactor.KeyguardSmartspaceInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.wallpapers.data.repository.WallpaperFocalAreaRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WallpaperFocalAreaInteractor implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = Reflection.getOrCreateKotlinClass(WallpaperFocalAreaInteractor.class).getSimpleName();
    private final CoroutineScope backgroundScope;
    private Context context;
    private final StateFlow hasFocalArea;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final SceneInteractor sceneInteractor;
    private final Flow shouldCollectFocalArea;
    private final Flow topAreaSectionBottom;
    private final Flow wallpaperFocalAreaBounds;
    private final Flow wallpaperFocalAreaBoundsOnLockscreen;
    private final WallpaperFocalAreaRepository wallpaperFocalAreaRepository;
    private final WallpaperInteractor wallpaperInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final float getSystemWallpaperMaximumScale(Context context) {
            float f = context.getResources().getFloat(Resources.getSystem().getIdentifier("config_wallpaperMaxScale", "dimen", "android"));
            if (f == 0.0f) {
                return 1.0f;
            }
            return f;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor$start$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C06251 implements FlowCollector {
            public /* synthetic */ WallpaperFocalAreaInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0.sendWallpaperFocalAreaBounds((RectF) obj);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WallpaperFocalAreaInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow wallpaperFocalAreaBoundsOnLockscreen = WallpaperFocalAreaInteractor.this.getWallpaperFocalAreaBoundsOnLockscreen();
                WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor = WallpaperFocalAreaInteractor.this;
                C06251 c06251 = new C06251();
                c06251.this$0 = wallpaperFocalAreaInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (wallpaperFocalAreaBoundsOnLockscreen.collect(c06251, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public WallpaperFocalAreaInteractor(Context context, WallpaperFocalAreaRepository wallpaperFocalAreaRepository, ShadeModeInteractor shadeModeInteractor, KeyguardSmartspaceInteractor keyguardSmartspaceInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, SceneInteractor sceneInteractor, CoroutineScope coroutineScope, WallpaperInteractor wallpaperInteractor) {
        this.context = context;
        this.wallpaperFocalAreaRepository = wallpaperFocalAreaRepository;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.sceneInteractor = sceneInteractor;
        this.backgroundScope = coroutineScope;
        this.wallpaperInteractor = wallpaperInteractor;
        StateFlow hasFocalArea = wallpaperInteractor.getHasFocalArea();
        this.hasFocalArea = hasFocalArea;
        Flow flowTransformLatest = FlowKt.transformLatest(hasFocalArea, new WallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1(this, null));
        this.shouldCollectFocalArea = flowTransformLatest;
        this.wallpaperFocalAreaBoundsOnLockscreen = FlowKt.transformLatest(flowTransformLatest, new WallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$2(this, null));
        Flow flowCombine = FlowKt.combine(wallpaperFocalAreaRepository.getNotificationDefaultTop(), keyguardSmartspaceInteractor.getBcSmartspaceVisibility(), new WallpaperFocalAreaInteractor$topAreaSectionBottom$3(this, null));
        this.topAreaSectionBottom = flowCombine;
        Flow flowCombine2 = FlowKt.combine(shadeModeInteractor.isFullWidthShade(), wallpaperFocalAreaRepository.getNotificationStackAbsoluteBottom(), wallpaperFocalAreaRepository.getShortcutAbsoluteTop(), flowCombine, new WallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1(this, null));
        WallpaperFocalAreaInteractor$special$$inlined$filter$2 wallpaperFocalAreaInteractor$special$$inlined$filter$2 = new WallpaperFocalAreaInteractor$special$$inlined$filter$2(0);
        wallpaperFocalAreaInteractor$special$$inlined$filter$2.$this_unsafeTransform$inlined = flowCombine2;
        VarHandle.storeStoreFence();
        this.wallpaperFocalAreaBounds = FlowKt.distinctUntilChanged(wallpaperFocalAreaInteractor$special$$inlined$filter$2);
    }

    public static /* synthetic */ void getShouldCollectFocalArea$annotations() {
    }

    public static /* synthetic */ void getWallpaperFocalAreaBounds$annotations() {
    }

    public static /* synthetic */ void getWallpaperFocalAreaBoundsOnLockscreen$annotations() {
    }

    public final Context getContext() {
        return this.context;
    }

    public final StateFlow getHasFocalArea() {
        return this.hasFocalArea;
    }

    public final Flow getShouldCollectFocalArea() {
        return this.shouldCollectFocalArea;
    }

    public final Flow getWallpaperFocalAreaBounds() {
        return this.wallpaperFocalAreaBounds;
    }

    public final Flow getWallpaperFocalAreaBoundsOnLockscreen() {
        return this.wallpaperFocalAreaBoundsOnLockscreen;
    }

    public final void sendTapPosition(float f, float f2) {
        float systemWallpaperMaximumScale = Companion.getSystemWallpaperMaximumScale(this.context);
        float f3 = this.context.getResources().getDisplayMetrics().widthPixels / 2.0f;
        float fM = ChangeSize$$ExternalSyntheticOutline0.m(f, f3, systemWallpaperMaximumScale, f3);
        float f4 = this.context.getResources().getDisplayMetrics().heightPixels / 2.0f;
        this.wallpaperInteractor.sendTapPosition(new PointF(fM, ChangeSize$$ExternalSyntheticOutline0.m(f2, f4, systemWallpaperMaximumScale, f4)));
    }

    public final void sendWallpaperFocalAreaBounds(RectF rectF) {
        this.wallpaperInteractor.sendWallpaperFocalAreaBounds(rectF);
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final void setMediaPlayerBottom(float f) {
        this.wallpaperFocalAreaRepository.getMediaPlayerBottom().setValue(Float.valueOf(f));
    }

    public final void setNotificationDefaultTop(float f) {
        this.wallpaperFocalAreaRepository.getNotificationDefaultTop().setValue(Float.valueOf(f));
    }

    public final void setNotificationStackAbsoluteBottom(float f) {
        this.wallpaperFocalAreaRepository.getNotificationStackAbsoluteBottom().setValue(Float.valueOf(f));
    }

    public final void setShortcutTop(float f) {
        this.wallpaperFocalAreaRepository.getShortcutAbsoluteTop().setValue(Float.valueOf(f));
    }

    public final void setSmallClockBottom(float f) {
        this.wallpaperFocalAreaRepository.getSmallClockViewBottom().setValue(Float.valueOf(f));
    }

    public final void setSmartspaceCardBottom(float f) {
        this.wallpaperFocalAreaRepository.getSmartspaceCardBottom().setValue(Float.valueOf(f));
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(null), 3);
    }
}
