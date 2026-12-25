package com.google.android.msdl.domain;

import android.os.Vibrator;
import com.google.android.msdl.data.model.FeedbackLevel;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.data.repository.MSDLRepository;
import com.google.android.msdl.logging.MSDLEvent;
import com.google.android.msdl.logging.MSDLHistoryLoggerImpl;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MSDLPlayerImpl implements MSDLPlayer {
    public static final Companion Companion = new Companion();
    private static final List<Integer> REQUIRED_PRIMITIVES = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 2, 7, 1, 8});
    private final Executor executor;
    private final MSDLHistoryLoggerImpl historyLogger = new MSDLHistoryLoggerImpl();
    private final MSDLRepository repository;
    private final Map<MSDLToken, Boolean> useHapticFallbackForToken;
    private final Vibrator vibrator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final List<Integer> getREQUIRED_PRIMITIVES() {
            return MSDLPlayerImpl.REQUIRED_PRIMITIVES;
        }
    }

    public MSDLPlayerImpl(MSDLRepository mSDLRepository, Vibrator vibrator, Executor executor, Map<MSDLToken, Boolean> map) {
        this.repository = mSDLRepository;
        this.vibrator = vibrator;
        this.executor = executor;
        this.useHapticFallbackForToken = map;
    }

    @Override // com.google.android.msdl.domain.MSDLPlayer
    public List<MSDLEvent> getHistory() {
        return this.historyLogger.getHistory();
    }

    @Override // com.google.android.msdl.domain.MSDLPlayer
    public FeedbackLevel getSystemFeedbackLevel() {
        return MSDLPlayer.Companion.getSYSTEM_FEEDBACK_LEVEL();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    @Override // com.google.android.msdl.domain.MSDLPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void playToken(com.google.android.msdl.data.model.MSDLToken r5, com.google.android.msdl.domain.InteractionProperties r6) {
        /*
            r4 = this;
            com.google.android.msdl.data.model.FeedbackLevel r0 = r4.getSystemFeedbackLevel()
            com.google.android.msdl.data.model.FeedbackLevel r1 = r5.getMinimumFeedbackLevel()
            int r0 = r0.compareTo(r1)
            if (r0 >= 0) goto L10
            goto Lb2
        L10:
            com.google.android.msdl.data.repository.MSDLRepository r0 = r4.repository
            com.google.android.msdl.data.model.HapticToken r1 = r5.getHapticToken()
            com.google.android.msdl.data.repository.MSDLRepositoryImpl r0 = (com.google.android.msdl.data.repository.MSDLRepositoryImpl) r0
            com.google.android.msdl.data.repository.MSDLHapticData r0 = r0.getHapticData(r1)
            com.google.android.msdl.data.repository.MSDLRepository r1 = r4.repository
            com.google.android.msdl.data.model.SoundToken r2 = r5.getSoundToken()
            com.google.android.msdl.data.repository.MSDLRepositoryImpl r1 = (com.google.android.msdl.data.repository.MSDLRepositoryImpl) r1
            r1.getAudioData(r2)
            if (r0 != 0) goto L2b
            goto Lb2
        L2b:
            java.lang.Object r0 = r0.get()
            boolean r1 = r0 instanceof com.google.android.msdl.data.model.HapticComposition
            r2 = 0
            if (r1 == 0) goto L37
            com.google.android.msdl.data.model.HapticComposition r0 = (com.google.android.msdl.data.model.HapticComposition) r0
            goto L38
        L37:
            r0 = r2
        L38:
            java.util.Map<com.google.android.msdl.data.model.MSDLToken, java.lang.Boolean> r1 = r4.useHapticFallbackForToken
            java.lang.Object r1 = r1.get(r5)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L4f
            if (r0 == 0) goto L4d
            android.os.VibrationEffect r0 = r0.getFallbackEffect()
            goto L6b
        L4d:
            r0 = r2
            goto L6b
        L4f:
            boolean r1 = r6 instanceof com.google.android.msdl.domain.InteractionProperties.DynamicVibrationScale
            if (r1 == 0) goto L65
            if (r0 == 0) goto L4d
            r1 = r6
            com.google.android.msdl.domain.InteractionProperties$DynamicVibrationScale r1 = (com.google.android.msdl.domain.InteractionProperties.DynamicVibrationScale) r1
            float r1 = r1.getScale()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            android.os.VibrationEffect r0 = com.google.android.msdl.domain.MSDLPlayerImplKt.composeIntoVibrationEffect(r0, r1, r2)
            goto L6b
        L65:
            if (r0 == 0) goto L4d
            android.os.VibrationEffect r0 = com.google.android.msdl.domain.MSDLPlayerImplKt.composeIntoVibrationEffect(r0, r2, r2)
        L6b:
            if (r0 == 0) goto Lb2
            android.os.Vibrator r1 = r4.vibrator
            boolean r1 = r1.hasVibrator()
            if (r1 != 0) goto L76
            goto Lb2
        L76:
            if (r6 == 0) goto L7c
            android.os.VibrationAttributes r2 = r6.getVibrationAttributes()
        L7c:
            if (r2 == 0) goto L83
            android.os.VibrationAttributes r1 = r6.getVibrationAttributes()
            goto L95
        L83:
            android.os.VibrationAttributes$Builder r1 = new android.os.VibrationAttributes$Builder
            r1.<init>()
            r2 = 18
            android.os.VibrationAttributes$Builder r1 = r1.setUsage(r2)
            android.os.VibrationAttributes r1 = r1.build()
            r1.getClass()
        L95:
            java.util.concurrent.Executor r2 = r4.executor
            com.google.android.msdl.domain.MSDLPlayerImpl$playData$1 r3 = new com.google.android.msdl.domain.MSDLPlayerImpl$playData$1
            r3.<init>()
            r3.this$0 = r4
            r3.$effect = r0
            r3.$attributes = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r2.execute(r3)
            com.google.android.msdl.logging.MSDLHistoryLoggerImpl r4 = r4.historyLogger
            com.google.android.msdl.logging.MSDLEvent r0 = new com.google.android.msdl.logging.MSDLEvent
            r0.<init>(r5, r6)
            r4.addEvent(r0)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.msdl.domain.MSDLPlayerImpl.playToken(com.google.android.msdl.data.model.MSDLToken, com.google.android.msdl.domain.InteractionProperties):void");
    }

    public String toString() {
        return StringsKt__IndentKt.trimIndent("\n            Default MSDL player implementation.\n            Vibrator: " + this.vibrator + "\n            Repository: " + this.repository + "\n        ");
    }
}
