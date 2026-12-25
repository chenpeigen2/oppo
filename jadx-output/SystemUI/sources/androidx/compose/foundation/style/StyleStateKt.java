package androidx.compose.foundation.style;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import com.heytap.accessory.constant.AFConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class StyleStateKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.style.StyleStateKt$rememberUpdatedStyleState$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // kotlin.jvm.functions.Function3
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            ((Number) obj3).intValue();
            return Unit.INSTANCE;
        }
    }

    public static final void checked(StyleScope styleScope, Style style) {
        ((ResolvedStyle) styleScope).state(StyleStateKey.Companion.getToggle(), style, new StyleStateKt$$ExternalSyntheticLambda0(8));
    }

    public static final void disabled(StyleScope styleScope, Style style) {
        ((ResolvedStyle) styleScope).state(StyleStateKey.Companion.getEnabled(), style, new StyleStateKt$$ExternalSyntheticLambda0(4));
    }

    public static final void focused(StyleScope styleScope, Style style) {
        ((ResolvedStyle) styleScope).state(StyleStateKey.Companion.getFocused(), style, new StyleStateKt$$ExternalSyntheticLambda0(1));
    }

    public static final void hovered(StyleScope styleScope, Style style) {
        ((ResolvedStyle) styleScope).state(StyleStateKey.Companion.getHovered(), style, new StyleStateKt$$ExternalSyntheticLambda0(6));
    }

    public static final void pressed(StyleScope styleScope, Style style) {
        ((ResolvedStyle) styleScope).state(StyleStateKey.Companion.getPressed(), style, new StyleStateKt$$ExternalSyntheticLambda0(2));
    }

    public static final StyleState rememberUpdatedStyleState(InteractionSource interactionSource, Function3 function3, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            function3 = AnonymousClass1.INSTANCE;
        }
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(interactionSource)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new MutableStyleState(interactionSource);
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableStyleState mutableStyleState = (MutableStyleState) objRememberedValue;
        function3.invoke(mutableStyleState, composer, Integer.valueOf(i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT));
        return mutableStyleState;
    }

    public static final void selected(StyleScope styleScope, Style style) {
        ((ResolvedStyle) styleScope).state(StyleStateKey.Companion.getSelected(), style, new StyleStateKt$$ExternalSyntheticLambda0(5));
    }

    public static final void triStateToggleIndeterminate(StyleScope styleScope, Style style) {
        ((ResolvedStyle) styleScope).state(StyleStateKey.Companion.getToggle(), style, new StyleStateKt$$ExternalSyntheticLambda0(7));
    }

    public static final void triStateToggleOff(StyleScope styleScope, Style style) {
        ((ResolvedStyle) styleScope).state(StyleStateKey.Companion.getToggle(), style, new StyleStateKt$$ExternalSyntheticLambda0(3));
    }

    public static final void triStateToggleOn(StyleScope styleScope, Style style) {
        ((ResolvedStyle) styleScope).state(StyleStateKey.Companion.getToggle(), style, new StyleStateKt$$ExternalSyntheticLambda0(0));
    }
}
