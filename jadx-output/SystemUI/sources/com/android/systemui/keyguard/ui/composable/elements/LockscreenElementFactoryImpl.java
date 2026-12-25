package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.compose.animation.scene.Key;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementFactory;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenElementFactoryImpl implements LockscreenElementFactory {
    private final LogBuffer blueprintLog;
    private final Map<Key, BaseLockscreenElement> elements;
    private final Logger logger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Builder {
        LockscreenElementFactoryImpl create(Map<Key, ? extends BaseLockscreenElement> map);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$TbuGaSdBJrWIAb7Luw1o1X5ywek(androidx.compose.ui.Modifier r6, com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope r7, com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement r8, com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl.$r8$lambda$TbuGaSdBJrWIAb7Luw1o1X5ywek(androidx.compose.ui.Modifier, com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope, com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement, com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LockscreenElementFactoryImpl(Map<Key, ? extends BaseLockscreenElement> map, LogBuffer logBuffer) {
        this.elements = map;
        this.blueprintLog = logBuffer;
        String simpleName = Reflection.getOrCreateKotlinClass(LockscreenElementFactoryImpl.class).getSimpleName();
        simpleName.getClass();
        this.logger = new Logger(logBuffer, simpleName);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementFactory
    public void LockscreenElement(LockscreenScope<?> lockscreenScope, Key key, Modifier modifier, Composer composer, int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        LockscreenElementFactoryImpl$$ExternalSyntheticLambda1 lockscreenElementFactoryImpl$$ExternalSyntheticLambda1;
        Composer composerStartRestartGroup = composer.startRestartGroup(236142841);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(key) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(236142841, i2, -1, "com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl.LockscreenElement (LockscreenElementFactoryImpl.kt:47)");
            }
            BaseLockscreenElement baseLockscreenElement = this.elements.get(key);
            if (baseLockscreenElement == null) {
                composerStartRestartGroup.startReplaceGroup(-224881201);
                Logger logger = this.logger;
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new LockscreenElementFactoryImpl$$ExternalSyntheticLambda0(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, (Function1) objRememberedValue, null);
                logMessageObtain.setStr1(String.valueOf(key));
                logger.getBuffer().commit(logMessageObtain);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda1 = new LockscreenElementFactoryImpl$$ExternalSyntheticLambda1(0);
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$0 = this;
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$1 = lockscreenScope;
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$2 = key;
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$3 = modifier;
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$4 = i;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(lockscreenElementFactoryImpl$$ExternalSyntheticLambda1);
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(-227186423);
            composerStartRestartGroup.endReplaceGroup();
            ProvidedValue providedValueProvides = AndroidCompositionLocals_androidKt.getLocalContext().provides(baseLockscreenElement.getContext());
            LockscreenElementFactoryImpl$$ExternalSyntheticLambda2 lockscreenElementFactoryImpl$$ExternalSyntheticLambda2 = new LockscreenElementFactoryImpl$$ExternalSyntheticLambda2();
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda2.f$0 = modifier;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda2.f$1 = lockscreenScope;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda2.f$2 = baseLockscreenElement;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda2.f$3 = this;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1579126986, true, lockscreenElementFactoryImpl$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda1 = new LockscreenElementFactoryImpl$$ExternalSyntheticLambda1(1);
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$0 = this;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$1 = lockscreenScope;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$2 = key;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$3 = modifier;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lockscreenElementFactoryImpl$$ExternalSyntheticLambda1);
        }
    }
}
