package com.android.systemui.screencapture.common.ui.compose;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.heytap.accessory.constant.AFConstants;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class LoadIconKt {
    public static final State loadIcon(DrawableLoaderViewModel drawableLoaderViewModel, int i, ContentDescription contentDescription, Composer composer, int i2) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-974625830, i2, -1, "com.android.systemui.screencapture.common.ui.compose.loadIcon (LoadIcon.kt:33)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        Object[] objArr = {drawableLoaderViewModel, context, Integer.valueOf(i)};
        boolean zChangedInstance = ((((i2 & 14) ^ 6) > 4 && composer.changedInstance(drawableLoaderViewModel)) || (i2 & 6) == 4) | composer.changedInstance(context) | ((((i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(i)) || (i2 & 48) == 32) | ((((i2 & 896) ^ 384) > 256 && composer.changed(contentDescription)) || (i2 & 384) == 256);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new LoadIconKt$loadIcon$1$1(drawableLoaderViewModel, context, i, contentDescription, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        State stateProduceState = SnapshotStateKt.produceState((Object) null, objArr, (Function2) objRememberedValue, composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateProduceState;
    }
}
