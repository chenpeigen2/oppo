package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import com.heytap.accessory.constant.AFConstants;
import kotlin.Deprecated;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultDebugIndication implements IndicationNodeFactory {
    public static final DefaultDebugIndication INSTANCE = new DefaultDebugIndication();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultDebugIndicationInstance extends Modifier.Node implements DrawModifierNode {
        private final InteractionSource interactionSource;
        public boolean isFocused;
        public boolean isHovered;
        public boolean isPressed;

        public DefaultDebugIndicationInstance(InteractionSource interactionSource) {
            this.interactionSource = interactionSource;
        }

        @Override // androidx.compose.ui.node.DrawModifierNode
        public void draw(ContentDrawScope contentDrawScope) {
            LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
            layoutNodeDrawScope.drawContent();
            if (this.isPressed) {
                long jM3018getBlack0d7_KjU = Color.Companion.m3018getBlack0d7_KjU();
                DrawScope.m3253drawRectnJ9OG0$default(layoutNodeDrawScope, ColorKt.Color(Color.m3002getRedimpl(jM3018getBlack0d7_KjU), Color.m3001getGreenimpl(jM3018getBlack0d7_KjU), Color.m2999getBlueimpl(jM3018getBlack0d7_KjU), 0.3f, Color.m3000getColorSpaceimpl(jM3018getBlack0d7_KjU)), 0L, layoutNodeDrawScope.mo3230getSizeNHjbRc(), 0.0f, null, null, 0, AFConstants.ACTION_DEVICE_INTERNAL_CONNECT);
            } else if (this.isHovered || this.isFocused) {
                long jM3018getBlack0d7_KjU2 = Color.Companion.m3018getBlack0d7_KjU();
                DrawScope.m3253drawRectnJ9OG0$default(layoutNodeDrawScope, ColorKt.Color(Color.m3002getRedimpl(jM3018getBlack0d7_KjU2), Color.m3001getGreenimpl(jM3018getBlack0d7_KjU2), Color.m2999getBlueimpl(jM3018getBlack0d7_KjU2), 0.1f, Color.m3000getColorSpaceimpl(jM3018getBlack0d7_KjU2)), 0L, layoutNodeDrawScope.mo3230getSizeNHjbRc(), 0.0f, null, null, 0, AFConstants.ACTION_DEVICE_INTERNAL_CONNECT);
            }
        }

        @Override // androidx.compose.ui.Modifier.Node
        public final void onAttach() {
            BuildersKt.launch$default(getCoroutineScope(), null, null, new DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1(this, null), 3);
        }
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public DelegatableNode create(InteractionSource interactionSource) {
        return new DefaultDebugIndicationInstance(interactionSource);
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public final int hashCode() {
        return -1;
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory, androidx.compose.foundation.Indication
    @Deprecated
    public /* bridge */ /* synthetic */ IndicationInstance rememberUpdatedInstance(InteractionSource interactionSource, Composer composer, int i) {
        return super.rememberUpdatedInstance(interactionSource, composer, i);
    }
}
