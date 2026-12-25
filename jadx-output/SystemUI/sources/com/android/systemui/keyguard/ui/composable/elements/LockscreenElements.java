package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenElements {
    private final LogBuffer blueprintLog;
    private final LockscreenElementFactoryImpl.Builder builder;
    private final Lazy elementProviders;
    private final KeyguardClockViewModel keyguardClockViewModel;
    private final Logger logger;

    public LockscreenElements(LockscreenElementFactoryImpl.Builder builder, KeyguardClockViewModel keyguardClockViewModel, Lazy lazy, LogBuffer logBuffer) {
        this.builder = builder;
        this.keyguardClockViewModel = keyguardClockViewModel;
        this.elementProviders = lazy;
        this.blueprintLog = logBuffer;
        String simpleName = Reflection.getOrCreateKotlinClass(LockscreenElements.class).getSimpleName();
        simpleName.getClass();
        this.logger = new Logger(logBuffer, simpleName);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Elements(com.android.compose.animation.scene.ContentScope r18, com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementContext r19, kotlin.jvm.functions.Function3 r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenElements.Elements(com.android.compose.animation.scene.ContentScope, com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementContext, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LockscreenElement(com.android.compose.animation.scene.ContentScope r22, com.android.compose.animation.scene.Key r23, androidx.compose.ui.Modifier r24, com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementContext r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenElements.LockscreenElement(com.android.compose.animation.scene.ContentScope, com.android.compose.animation.scene.Key, androidx.compose.ui.Modifier, com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementContext, androidx.compose.runtime.Composer, int, int):void");
    }

    public final LockscreenElementFactoryImpl rememberElementFactory(Composer composer, int i) {
        ClockFaceController largeClock;
        ClockFaceController smallClock;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-762812557, i, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenElements.rememberElementFactory (LockscreenElements.kt:65)");
        }
        State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(this.keyguardClockViewModel.getCurrentClock(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
        SpreadBuilder spreadBuilder = new SpreadBuilder(3);
        spreadBuilder.addSpread(((Collection) this.elementProviders.get()).toArray(new LockscreenElementProvider[0]));
        ClockController clockController = (ClockController) stateCollectAsStateWithLifecycle.getValue();
        spreadBuilder.add((clockController == null || (smallClock = clockController.getSmallClock()) == null) ? null : smallClock.getLayout());
        ClockController clockController2 = (ClockController) stateCollectAsStateWithLifecycle.getValue();
        spreadBuilder.add((clockController2 == null || (largeClock = clockController2.getLargeClock()) == null) ? null : largeClock.getLayout());
        List listListOf = CollectionsKt__CollectionsKt.listOf(spreadBuilder.list.toArray(new LockscreenElementProvider[spreadBuilder.list.size()]));
        boolean zChanged = composer.changed(listListOf);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listListOf);
            ArrayList arrayList = new ArrayList();
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((LockscreenElementProvider) it.next()).getElements());
            }
            List<BaseLockscreenElement> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new LockscreenElements$rememberElementFactory$lambda$10$$inlined$sortedBy$1());
            LockscreenElementFactoryImpl.Builder builder = this.builder;
            Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
            for (BaseLockscreenElement baseLockscreenElement : listSortedWith) {
                BaseLockscreenElement baseLockscreenElement2 = (BaseLockscreenElement) mapCreateMapBuilder.get(baseLockscreenElement.getKey());
                if (baseLockscreenElement2 != null && baseLockscreenElement2.getSource().getPriority() >= baseLockscreenElement.getSource().getPriority()) {
                    Logger logger = this.logger;
                    LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new LockscreenElements$$ExternalSyntheticLambda3(), null);
                    logMessageObtain.setStr1(String.valueOf(baseLockscreenElement2));
                    logMessageObtain.setInt1(baseLockscreenElement2.getSource().getPriority());
                    logMessageObtain.setStr2(String.valueOf(baseLockscreenElement));
                    logMessageObtain.setInt2(baseLockscreenElement.getSource().getPriority());
                    logMessageObtain.setStr3(String.valueOf(baseLockscreenElement.getKey()));
                    logger.getBuffer().commit(logMessageObtain);
                    if (baseLockscreenElement2.getSource().getPriority() > baseLockscreenElement.getSource().getPriority()) {
                    }
                }
                mapCreateMapBuilder.put(baseLockscreenElement.getKey(), baseLockscreenElement);
            }
            objRememberedValue = builder.create(MapsKt__MapsJVMKt.build(mapCreateMapBuilder));
            composer.updateRememberedValue(objRememberedValue);
        }
        LockscreenElementFactoryImpl lockscreenElementFactoryImpl = (LockscreenElementFactoryImpl) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return lockscreenElementFactoryImpl;
    }
}
