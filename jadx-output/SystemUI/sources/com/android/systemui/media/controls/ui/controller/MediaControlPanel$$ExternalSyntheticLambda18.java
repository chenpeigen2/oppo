package com.android.systemui.media.controls.ui.controller;

import android.content.Intent;
import android.widget.ImageButton;
import com.android.systemui.media.controls.shared.model.MediaAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda18 implements Function2 {
    public /* synthetic */ MediaControlPanel f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Intent intent = MediaControlPanel.SETTINGS_INTENT;
        this.f$0.bindButtonCommon((ImageButton) obj, (MediaAction) obj2);
        return Unit.INSTANCE;
    }
}
