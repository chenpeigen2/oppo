package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.TextFieldStateKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.TextFieldKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.systemui.R;
import com.android.systemui.notifications.intelligence.rules.shared.model.KeywordsModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class KeywordChoiceScreenKt {
    public static final void AddKeywordButton(Function0 function0, Composer composer, int i) {
        Function0 function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(-619360146);
        int i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-619360146, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.AddKeywordButton (KeywordChoiceScreen.kt:75)");
            }
            function02 = function0;
            IconButtonKt.IconButton(function02, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$KeywordChoiceScreenKt.INSTANCE.m6142xbb84027c(), composerStartRestartGroup, (i2 & 14) | 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function02 = function0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            KeywordChoiceScreenKt$$ExternalSyntheticLambda5 keywordChoiceScreenKt$$ExternalSyntheticLambda5 = new KeywordChoiceScreenKt$$ExternalSyntheticLambda5();
            keywordChoiceScreenKt$$ExternalSyntheticLambda5.f$0 = function02;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(keywordChoiceScreenKt$$ExternalSyntheticLambda5);
        }
    }

    public static final void KeywordChoiceScreen(RulesScreenViewState.EditField.Keywords keywords, Function0 function0, Composer composer, int i) {
        int i2;
        List<String> listEmptyList;
        Composer composerStartRestartGroup = composer.startRestartGroup(-330710576);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(keywords) : composerStartRestartGroup.changedInstance(keywords) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-330710576, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.KeywordChoiceScreen (KeywordChoiceScreen.kt:36)");
            }
            KeywordsModel keywords2 = keywords.getViewModel().getRule().getFilter().getKeywords();
            if (keywords2 == null || (listEmptyList = keywords2.getKeywords()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.notification_rules_field_keyword, composerStartRestartGroup, 0);
            int i3 = i2;
            List<String> list = listEmptyList;
            Function1 onKeywordsSaved = keywords.getOnKeywordsSaved();
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new KeywordChoiceScreenKt$$ExternalSyntheticLambda0();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new KeywordChoiceScreenKt$$ExternalSyntheticLambda0();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function12 = (Function1) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new KeywordChoiceScreenKt$$ExternalSyntheticLambda0();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            EditScreenKt.EditScreen(strStringResource, list, onKeywordsSaved, function0, function1, function12, null, (Function1) objRememberedValue3, ComposableSingletons$KeywordChoiceScreenKt.INSTANCE.getLambda$93727741$vendor__oplus__packages__apps__systemui__pods__notifications__intelligence__rules__ui__android_common__com_android_systemui_notifications_intelligence_rules_ui_main(), null, composerStartRestartGroup, ((i3 << 6) & 7168) | 920346624);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            KeywordChoiceScreenKt$$ExternalSyntheticLambda1 keywordChoiceScreenKt$$ExternalSyntheticLambda1 = new KeywordChoiceScreenKt$$ExternalSyntheticLambda1();
            keywordChoiceScreenKt$$ExternalSyntheticLambda1.f$0 = keywords;
            keywordChoiceScreenKt$$ExternalSyntheticLambda1.f$1 = function0;
            keywordChoiceScreenKt$$ExternalSyntheticLambda1.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(keywordChoiceScreenKt$$ExternalSyntheticLambda1);
        }
    }

    public static final void KeywordInputField(SelectionHandler selectionHandler, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2012080821);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(selectionHandler) : composerStartRestartGroup.changedInstance(selectionHandler) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2012080821, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.KeywordInputField (KeywordChoiceScreen.kt:56)");
            }
            TextFieldState textFieldStateM817rememberTextFieldStateLepunE = TextFieldStateKt.m817rememberTextFieldStateLepunE(null, 0L, composerStartRestartGroup, 0, 3);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null);
            KeywordChoiceScreenKt$$ExternalSyntheticLambda2 keywordChoiceScreenKt$$ExternalSyntheticLambda2 = new KeywordChoiceScreenKt$$ExternalSyntheticLambda2();
            keywordChoiceScreenKt$$ExternalSyntheticLambda2.f$0 = selectionHandler;
            keywordChoiceScreenKt$$ExternalSyntheticLambda2.f$1 = textFieldStateM817rememberTextFieldStateLepunE;
            VarHandle.storeStoreFence();
            TextFieldKt.TextField(textFieldStateM817rememberTextFieldStateLepunE, modifierFillMaxWidth$default, false, false, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(156505028, true, keywordChoiceScreenKt$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, composerStartRestartGroup, 805306416, 0, 0, 33553916);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            KeywordChoiceScreenKt$$ExternalSyntheticLambda3 keywordChoiceScreenKt$$ExternalSyntheticLambda3 = new KeywordChoiceScreenKt$$ExternalSyntheticLambda3();
            keywordChoiceScreenKt$$ExternalSyntheticLambda3.f$0 = selectionHandler;
            keywordChoiceScreenKt$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(keywordChoiceScreenKt$$ExternalSyntheticLambda3);
        }
    }
}
