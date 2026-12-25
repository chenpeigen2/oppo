package com.google.android.msdl.domain;

import android.os.Vibrator;
import android.util.Log;
import com.google.android.msdl.data.model.FeedbackLevel;
import com.google.android.msdl.data.model.HapticComposition;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.data.repository.MSDLHapticData;
import com.google.android.msdl.data.repository.MSDLRepositoryImpl;
import com.google.android.msdl.logging.MSDLEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface MSDLPlayer {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static FeedbackLevel SYSTEM_FEEDBACK_LEVEL = FeedbackLevel.DEFAULT;

        public final MSDLPlayer createPlayer(Vibrator vibrator, Executor executor, Map<MSDLToken, Boolean> map) {
            if (vibrator == null) {
                Log.w("MSDLPlayer", "A null vibrator was used to create a MSDLPlayer. An empty player was created");
                return new EmptyMSDLPlayer();
            }
            MSDLRepositoryImpl mSDLRepositoryImpl = new MSDLRepositoryImpl();
            if (map == null) {
                List<Integer> required_primitives = MSDLPlayerImpl.Companion.getREQUIRED_PRIMITIVES();
                int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(required_primitives, 10));
                if (iMapCapacity < 16) {
                    iMapCapacity = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
                for (Object obj : required_primitives) {
                    linkedHashMap.put(obj, Boolean.valueOf(ArraysKt___ArraysKt.first(vibrator.arePrimitivesSupported(((Number) obj).intValue()))));
                }
                EnumEntries entries = MSDLToken.getEntries();
                int iMapCapacity2 = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iMapCapacity2 >= 16 ? iMapCapacity2 : 16);
                for (Object obj2 : entries) {
                    MSDLHapticData hapticData = mSDLRepositoryImpl.getHapticData(((MSDLToken) obj2).getHapticToken());
                    Object obj3 = hapticData != null ? hapticData.get() : null;
                    HapticComposition hapticComposition = obj3 instanceof HapticComposition ? (HapticComposition) obj3 : null;
                    linkedHashMap2.put(obj2, Boolean.valueOf(hapticComposition != null ? MSDLPlayerKt.shouldPlayFallback(hapticComposition, linkedHashMap) : false));
                }
                map = linkedHashMap2;
            }
            return new MSDLPlayerImpl(mSDLRepositoryImpl, vibrator, executor, map);
        }

        public final FeedbackLevel getSYSTEM_FEEDBACK_LEVEL() {
            return SYSTEM_FEEDBACK_LEVEL;
        }

        public final void setSYSTEM_FEEDBACK_LEVEL(FeedbackLevel feedbackLevel) {
            SYSTEM_FEEDBACK_LEVEL = feedbackLevel;
        }
    }

    List<MSDLEvent> getHistory();

    FeedbackLevel getSystemFeedbackLevel();

    void playToken(MSDLToken mSDLToken, InteractionProperties interactionProperties);
}
