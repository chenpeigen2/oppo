package com.oplus.systemui.volume.repository;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.volume.OplusVolumeDialogImpl;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.utils.OplusSuperVolumeUtil;
import com.oplus.systemui.volume.view.OplusVolumeRow;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SuperVolumeRepository {
    private static final String SUPER_VOLUME_ALARM_SPEAKER = "super_volume_alarm_speaker";
    private static final String SUPER_VOLUME_CALL_EARPIECE = "super_volume_call_earpiece";
    private static final String SUPER_VOLUME_CALL_SPEAKER = "super_volume_call_speaker";
    private static final String SUPER_VOLUME_MUSIC_SPEAKER = "super_volume_music_speaker";
    private static final String SUPER_VOLUME_NOTIFICATION_SPEAKER = "super_volume_notification_speaker";
    private static final String SUPER_VOLUME_RING_SPEAKER = "super_volume_ring_speaker";
    public static final String TAG = "SuperVolumeRepository";
    private final Context context;
    private final CoroutineScope repositoryScope;
    private final SharedFlow settingChanges;
    private final OplusVolumeDialogImpl volumeInteractor;
    public static final Companion Companion = new Companion();
    private static final int[] mSuperVolumeRows = {3, 2, 5, 4, 0};
    private final Uri mMusicSuperVolumeUri = Settings.System.getUriFor(SUPER_VOLUME_MUSIC_SPEAKER);
    private final Uri mAlarmSuperVolumeUri = Settings.System.getUriFor(SUPER_VOLUME_ALARM_SPEAKER);
    private final Uri mRingSuperVolumeUri = Settings.System.getUriFor(SUPER_VOLUME_RING_SPEAKER);
    private final Uri mNotificationSuperVolumeUri = Settings.System.getUriFor(SUPER_VOLUME_NOTIFICATION_SPEAKER);
    private final Uri mCallSuperVolumeUri = Settings.System.getUriFor(SUPER_VOLUME_CALL_EARPIECE);
    private final Uri mCallSuperVolumeSpeakerUri = Settings.System.getUriFor(SUPER_VOLUME_CALL_SPEAKER);
    public int mSupervolumeStringId = R.string.super_volume_percentage;
    private final MutableStateFlow _superVolumeStates = StateFlowKt.MutableStateFlow(MapsKt__MapsKt.emptyMap());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final int[] getMSuperVolumeRows() {
            return SuperVolumeRepository.mSuperVolumeRows;
        }

        public final boolean readMusicSuperVolumeState(Context context) {
            return Settings.System.getIntForUser(context.getContentResolver(), SuperVolumeRepository.SUPER_VOLUME_MUSIC_SPEAKER, 0, -2) == 1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.repository.SuperVolumeRepository$handleStreamChange$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $stream;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$stream = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SuperVolumeRepository.this.new AnonymousClass2(this.$stream, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OplusVolumeDialogImpl oplusVolumeDialogImpl = SuperVolumeRepository.this.volumeInteractor;
            OplusVolumeRow oplusVolumeRowFindRow = oplusVolumeDialogImpl.findRow(this.$stream);
            if (oplusVolumeRowFindRow != null) {
                oplusVolumeDialogImpl.recheckH(oplusVolumeRowFindRow);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.repository.SuperVolumeRepository$handleStreamChange$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SuperVolumeRepository.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OplusVolumeDialogImpl oplusVolumeDialogImpl = SuperVolumeRepository.this.volumeInteractor;
            oplusVolumeDialogImpl.mOplusVolumeTipsControler.showSuperVolumeToast(oplusVolumeDialogImpl.mContext, oplusVolumeDialogImpl.mExpanded, R.string.super_volume_toast_message);
            return Unit.INSTANCE;
        }
    }

    public SuperVolumeRepository(Context context, OplusVolumeDialogImpl oplusVolumeDialogImpl) {
        this.context = context;
        this.volumeInteractor = oplusVolumeDialogImpl;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus(Dispatchers.getDefault()));
        this.repositoryScope = CoroutineScope;
        SharedFlow sharedFlowShareIn = FlowKt.shareIn(FlowKt.callbackFlow(new SuperVolumeRepository$settingChanges$1(this, null)), CoroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 5000L, 2), 0);
        this.settingChanges = sharedFlowShareIn;
        VolumeFeatureOption.INSTANCE.getClass();
        if (VolumeFeatureOption.isOplusSuperVolume()) {
            FlowKt.launchIn(FlowKt.onEach(sharedFlowShareIn, new SuperVolumeRepository$observeSettings$1(this, null)), CoroutineScope);
        }
    }

    public static Pair cacheKey(int i, int i2) {
        return i == 0 ? TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)) : TuplesKt.to(Integer.valueOf(i), 0);
    }

    public final int getSuperCallStreamVolumeDevice(int i, AudioManager audioManager, boolean z) {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (!FlavorOneFeatureOption.isFlavorOneDevice() && z) {
            return 0;
        }
        int devicesForStream = audioManager.getDevicesForStream(i);
        boolean z2 = devicesForStream == 1;
        boolean z3 = devicesForStream == 2;
        if (z2) {
            return 1;
        }
        if (FlavorOneFeatureOption.isFlavorOneDevice() && z3) {
            return 2;
        }
        return devicesForStream;
    }

    public final boolean getSuperVolumeState(int i, int i2) {
        Pair pairCacheKey = cacheKey(i, i2);
        Map map = (Map) this._superVolumeStates.getValue();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Object obj = map.get(pairCacheKey);
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("getSuperVolumeState stream=", i, i2, " superCallDevice=", " key=");
            sbM.append(pairCacheKey);
            sbM.append(" currentState=");
            sbM.append(map);
            sbM.append(" cachedValue=");
            sbM.append(obj);
            Log.d("SystemUi--Volume", "SuperVolumeRepository-->".concat(sbM.toString()));
        }
        Boolean bool = (Boolean) map.get(pairCacheKey);
        return bool != null ? bool.booleanValue() : readSuperVolumeStateFromSettings(i, i2);
    }

    public final void handleStreamChange(int i, int i2) {
        Object value;
        Map mutableMap;
        boolean superVolumeStateFromSettings = readSuperVolumeStateFromSettings(i, i2);
        MutableStateFlow mutableStateFlow = this._superVolumeStates;
        do {
            value = mutableStateFlow.getValue();
            mutableMap = MapsKt__MapsKt.toMutableMap((Map) value);
            mutableMap.put(cacheKey(i, i2), Boolean.valueOf(superVolumeStateFromSettings));
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, mutableMap));
        BuildersKt.launch$default(this.repositoryScope, Dispatchers.getMain(), null, new AnonymousClass2(i, null), 2);
        if (superVolumeStateFromSettings) {
            BuildersKt.launch$default(this.repositoryScope, Dispatchers.getMain(), null, new AnonymousClass3(null), 2);
        }
    }

    public final void initSuperVolume(int i) {
        Object value;
        Map mapCreateMapBuilder;
        VolumeFeatureOption.INSTANCE.getClass();
        if (VolumeFeatureOption.isOplusSuperVolume()) {
            MutableStateFlow mutableStateFlow = this._superVolumeStates;
            do {
                value = mutableStateFlow.getValue();
                mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
                mapCreateMapBuilder.putAll((Map) value);
                mapCreateMapBuilder.put(cacheKey(3, 0), Boolean.valueOf(getSuperVolumeState(3, 0)));
                mapCreateMapBuilder.put(cacheKey(4, 0), Boolean.valueOf(getSuperVolumeState(4, 0)));
                mapCreateMapBuilder.put(cacheKey(2, 0), Boolean.valueOf(getSuperVolumeState(2, 0)));
                mapCreateMapBuilder.put(cacheKey(5, 0), Boolean.valueOf(getSuperVolumeState(5, 0)));
                VolumeFeatureOption.INSTANCE.getClass();
                if (VolumeFeatureOption.isOplusSuperVolumeCall()) {
                    mapCreateMapBuilder.put(cacheKey(0, i), Boolean.valueOf(getSuperVolumeState(0, i)));
                }
            } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, MapsKt__MapsJVMKt.build(mapCreateMapBuilder)));
        }
    }

    public final boolean readSuperVolumeStateFromSettings(int i, int i2) {
        String str;
        if (i == 0) {
            str = i2 != 1 ? i2 != 2 ? "" : SUPER_VOLUME_CALL_SPEAKER : SUPER_VOLUME_CALL_EARPIECE;
        } else if (i == 2) {
            str = SUPER_VOLUME_RING_SPEAKER;
        } else if (i == 3) {
            str = SUPER_VOLUME_MUSIC_SPEAKER;
        } else if (i == 4) {
            str = SUPER_VOLUME_ALARM_SPEAKER;
        } else {
            if (i != 5) {
                return false;
            }
            str = SUPER_VOLUME_NOTIFICATION_SPEAKER;
        }
        if (str.length() == 0) {
            return false;
        }
        FlavorOneFeatureOption.INSTANCE.getClass();
        return (FlavorOneFeatureOption.isFlavorOneDevice() || !SUPER_VOLUME_CALL_SPEAKER.equals(str)) && Settings.System.getIntForUser(this.context.getContentResolver(), str, -1, -2) == 1;
    }

    public final void showSuperVolume(boolean z, OplusVolumeRow oplusVolumeRow) {
        int oplusSuperVolumeLevel;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", KeyguardVFXController$$ExternalSyntheticOutline0.m("showSuperVolume isShow=", oplusVolumeRow.getStream(), " ,row stream=", "SuperVolumeRepository-->", z));
        }
        VolumeFeatureOption.INSTANCE.getClass();
        if (VolumeFeatureOption.isOplusSuperVolume()) {
            if ((oplusVolumeRow.getStream() != 3 && oplusVolumeRow.getStream() != 2 && oplusVolumeRow.getStream() != 4 && oplusVolumeRow.getStream() != 5) || (oplusSuperVolumeLevel = OplusSuperVolumeUtil.getOplusSuperVolumeLevel()) == 200) {
                this.mSupervolumeStringId = R.string.super_volume_percentage;
            } else if (oplusSuperVolumeLevel == 300) {
                this.mSupervolumeStringId = R.string.super_volume_percentage_3;
            } else if (oplusSuperVolumeLevel == 400) {
                this.mSupervolumeStringId = R.string.super_volume_percentage_4;
            }
            if (!z) {
                OplusVolumeSeekBar slider = oplusVolumeRow.getSlider();
                if (slider != null) {
                    slider.mShowText = false;
                    slider.invalidate();
                }
                OplusVolumeSeekBar slider2 = oplusVolumeRow.getSlider();
                if (slider2 != null) {
                    slider2.setIsShowSuperVolume(false);
                    return;
                }
                return;
            }
            OplusVolumeSeekBar slider3 = oplusVolumeRow.getSlider();
            if (slider3 == null || slider3.getThickType() != 0) {
                OplusVolumeSeekBar slider4 = oplusVolumeRow.getSlider();
                if (slider4 != null) {
                    slider4.mShowText = false;
                    slider4.invalidate();
                }
            } else {
                OplusVolumeSeekBar slider5 = oplusVolumeRow.getSlider();
                if (slider5 != null) {
                    slider5.mShowText = true;
                    slider5.invalidate();
                }
                OplusVolumeSeekBar slider6 = oplusVolumeRow.getSlider();
                if (slider6 != null) {
                    slider6.setText(this.context.getString(this.mSupervolumeStringId));
                }
            }
            OplusVolumeSeekBar slider7 = oplusVolumeRow.getSlider();
            if (slider7 != null) {
                slider7.setIsShowSuperVolume(true);
            }
        }
    }
}
