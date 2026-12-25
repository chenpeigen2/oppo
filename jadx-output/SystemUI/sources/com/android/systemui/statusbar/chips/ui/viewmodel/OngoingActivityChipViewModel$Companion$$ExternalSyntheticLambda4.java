package com.android.systemui.statusbar.chips.ui.viewmodel;

import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ Logger f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ StatusBarNotificationChipsInteractor f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Logger logger = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        String str = this.f$2;
        StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor = this.f$3;
        OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3 ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3 = new OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3(1);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda3, null);
        logMessageObtain.setStr1(str);
        logger.getBuffer().commit(logMessageObtain);
        BuildersKt.launch$default(coroutineScope, null, null, new OngoingActivityChipViewModel$Companion$createNotificationToggleClickListener$1$3(statusBarNotificationChipsInteractor, str, null), 3);
        return Unit.INSTANCE;
    }
}
