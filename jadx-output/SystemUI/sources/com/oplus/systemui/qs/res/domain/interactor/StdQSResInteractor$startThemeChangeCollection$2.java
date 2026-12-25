package com.oplus.systemui.qs.res.domain.interactor;

import android.content.Intent;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.fragments.FragmentHostManager;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.qs.res.data.repository.QSThemeConfigRepository;
import com.oplusos.systemui.common.receiver.ThemeReceiver;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StdQSResInteractor$startThemeChangeCollection$2 implements FlowCollector {
    public /* synthetic */ StdQSResInteractor this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FragmentHostManager fragmentHostManager;
        Intent intent = (Intent) obj;
        boolean booleanExtra = intent.getBooleanExtra("theme_skin_changed", false);
        QSThemeConfigRepository.Companion companion = QSThemeConfigRepository.Companion;
        StdQSResInteractor stdQSResInteractor = this.this$0;
        boolean zIsGlobalThemeSupportOutline = companion.isGlobalThemeSupportOutline(stdQSResInteractor.context);
        if (booleanExtra && !zIsGlobalThemeSupportOutline) {
            stdQSResInteractor.personalityRepository.resetQSShapeType();
        }
        boolean booleanExtra2 = intent.getBooleanExtra(ThemeReceiver.MATERIAL_COLOR_MODE, false);
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("themeChangeEvent: skinChanged=", ", supportOutline=", ", colorMode=", booleanExtra, zIsGlobalThemeSupportOutline);
        sbM.append(booleanExtra2);
        LogUtil.i$default(LogUtil.TAG_QS, "StdQSResInteractor", sbM.toString(), null, 8);
        if (!booleanExtra2 && (fragmentHostManager = FragmentHostManager.get(QSFragmentHelper.getInstance().getQsContainer())) != null) {
            fragmentHostManager.reloadFragments();
        }
        return Unit.INSTANCE;
    }
}
