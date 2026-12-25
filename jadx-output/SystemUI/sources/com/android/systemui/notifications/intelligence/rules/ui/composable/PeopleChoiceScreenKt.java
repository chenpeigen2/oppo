package com.android.systemui.notifications.intelligence.rules.ui.composable;

import android.content.Context;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PeopleChoiceScreenKt {
    /* renamed from: ContactIcon-DzVHIIc, reason: not valid java name */
    public static final void m6145ContactIconDzVHIIc(PersonModel.Contact contact, float f, Function4 function4, Modifier modifier, Composer composer, int i) {
        int i2;
        float f2;
        Function4 function42;
        Composer composerStartRestartGroup = composer.startRestartGroup(-480753021);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(contact) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function4) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-480753021, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ContactIcon (PeopleChoiceScreen.kt:96)");
            }
            int i3 = i2 << 3;
            f2 = f;
            function42 = function4;
            AysncUriImageKt.m6137AsyncUriImageosbwsH8(contact.getPhotoUri(), contact.getDisplayLabel(), f2, function42, ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ComposableSingletons$PeopleChoiceScreenKt.INSTANCE.getLambda$686510280$vendor__oplus__packages__apps__systemui__pods__notifications__intelligence__rules__ui__android_common__com_android_systemui_notifications_intelligence_rules_ui_main(), composerStartRestartGroup, (i3 & 896) | 196608 | (i3 & 7168), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            f2 = f;
            function42 = function4;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PeopleChoiceScreenKt$$ExternalSyntheticLambda8 peopleChoiceScreenKt$$ExternalSyntheticLambda8 = new PeopleChoiceScreenKt$$ExternalSyntheticLambda8();
            peopleChoiceScreenKt$$ExternalSyntheticLambda8.f$0 = contact;
            peopleChoiceScreenKt$$ExternalSyntheticLambda8.f$1 = f2;
            peopleChoiceScreenKt$$ExternalSyntheticLambda8.f$2 = function42;
            peopleChoiceScreenKt$$ExternalSyntheticLambda8.f$3 = modifier;
            peopleChoiceScreenKt$$ExternalSyntheticLambda8.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(peopleChoiceScreenKt$$ExternalSyntheticLambda8);
        }
    }

    /* renamed from: ConversationPartnerIcon-uFdPcIQ, reason: not valid java name */
    public static final void m6146ConversationPartnerIconuFdPcIQ(PersonModel.ConversationPartner conversationPartner, float f, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1336081938);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(conversationPartner) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1336081938, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ConversationPartnerIcon (PeopleChoiceScreen.kt:116)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Alignment.Companion companion = Alignment.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Painter painterRememberDrawablePainter = DrawablePainterKt.rememberDrawablePainter(conversationPartner.getAvatarIcon().loadDrawable(context), composerStartRestartGroup, 0);
            Modifier.Companion companion3 = Modifier.Companion;
            ImageKt.Image(painterRememberDrawablePainter, (String) null, SizeKt.fillMaxSize$default(companion3, 0.0f, 1, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 440, 120);
            ImageKt.Image(DrawablePainterKt.rememberDrawablePainter(conversationPartner.getAppBadgeIcon(), composerStartRestartGroup, 0), (String) null, boxScopeInstance.align(SizeKt.m504size3ABfNKs(companion3, Dp.m4514constructorimpl(0.42f * f)), companion.getBottomEnd()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 56, 120);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PeopleChoiceScreenKt$$ExternalSyntheticLambda7 peopleChoiceScreenKt$$ExternalSyntheticLambda7 = new PeopleChoiceScreenKt$$ExternalSyntheticLambda7();
            peopleChoiceScreenKt$$ExternalSyntheticLambda7.f$0 = conversationPartner;
            peopleChoiceScreenKt$$ExternalSyntheticLambda7.f$1 = f;
            peopleChoiceScreenKt$$ExternalSyntheticLambda7.f$2 = modifier;
            peopleChoiceScreenKt$$ExternalSyntheticLambda7.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(peopleChoiceScreenKt$$ExternalSyntheticLambda7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PeopleChoiceScreen(com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState.EditField.People r17, kotlin.jvm.functions.Function0 r18, androidx.compose.runtime.Composer r19, int r20) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.PeopleChoiceScreenKt.PeopleChoiceScreen(com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState$EditField$People, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* renamed from: PersonIcon-DzVHIIc, reason: not valid java name */
    public static final void m6147PersonIconDzVHIIc(PersonModel personModel, float f, Function4 function4, Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        float f2;
        Function4 function42;
        Composer composerStartRestartGroup = composer.startRestartGroup(1358253726);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(personModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function4) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1358253726, i3, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.PersonIcon (PeopleChoiceScreen.kt:76)");
            }
            if (personModel instanceof PersonModel.Contact) {
                composerStartRestartGroup.startReplaceGroup(-388219661);
                f2 = f;
                function42 = function4;
                m6145ContactIconDzVHIIc((PersonModel.Contact) personModel, f2, function42, SizeKt.m504size3ABfNKs(modifier, f), composerStartRestartGroup, i3 & 1008);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                f2 = f;
                function42 = function4;
                if (!(personModel instanceof PersonModel.ConversationPartner)) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup, -388221412);
                }
                composerStartRestartGroup.startReplaceGroup(-388212087);
                m6146ConversationPartnerIconuFdPcIQ((PersonModel.ConversationPartner) personModel, f2, SizeKt.m504size3ABfNKs(modifier, f2), composerStartRestartGroup, i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            f2 = f;
            function42 = function4;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PeopleChoiceScreenKt$$ExternalSyntheticLambda0 peopleChoiceScreenKt$$ExternalSyntheticLambda0 = new PeopleChoiceScreenKt$$ExternalSyntheticLambda0();
            peopleChoiceScreenKt$$ExternalSyntheticLambda0.f$0 = personModel;
            peopleChoiceScreenKt$$ExternalSyntheticLambda0.f$1 = f2;
            peopleChoiceScreenKt$$ExternalSyntheticLambda0.f$2 = function42;
            peopleChoiceScreenKt$$ExternalSyntheticLambda0.f$3 = modifier;
            peopleChoiceScreenKt$$ExternalSyntheticLambda0.f$4 = i;
            peopleChoiceScreenKt$$ExternalSyntheticLambda0.f$5 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(peopleChoiceScreenKt$$ExternalSyntheticLambda0);
        }
    }
}
