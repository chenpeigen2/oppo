package com.coui.appcompat.searchview;

import android.content.Context;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.searchview.params.IconCollapseToNormalParams;
import com.coui.appcompat.searchview.params.IconCollapseToNormalParamsHigh;
import com.coui.appcompat.searchview.params.IconCollapseToNormalParamsLow;
import com.coui.appcompat.searchview.params.IconExpandToEditParams;
import com.coui.appcompat.searchview.params.IconExpandToEditParamsHigh;
import com.coui.appcompat.searchview.params.IconExpandToEditParamsLow;
import com.coui.appcompat.searchview.params.StateChangedToEditParams;
import com.coui.appcompat.searchview.params.StateChangedToEditParamsHigh;
import com.coui.appcompat.searchview.params.StateChangedToEditParamsLow;
import com.coui.appcompat.searchview.params.StateChangedToNormalParams;
import com.coui.appcompat.searchview.params.StateChangedToNormalParamsHigh;
import com.coui.appcompat.searchview.params.StateChangedToNormalParamsLow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SearchBarParamProvider {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements SearchBarParamProvider {
        public final IconCollapseToNormalParams mIconCollapseToNormalParams;
        public final IconExpandToEditParams mIconExpandToEditParams;
        public final StateChangedToEditParams mStateChangedToEditParams;
        public final StateChangedToNormalParams mStateChangedToNormalParams;

        public Default(Context context) {
            if (COUIMaterialStateManager.INSTANCE.isLowAnimationLevel()) {
                this.mIconCollapseToNormalParams = new IconCollapseToNormalParamsLow(0.5f, 0.5f, 0.0f, 0.3f, 0.0f, 0.3f, 0.001f, 0.001f, 0.001f);
                this.mIconExpandToEditParams = new IconExpandToEditParamsLow(0.5f, 0.5f, 0.0f, 0.3f, 0.0f, 0.3f, 0.001f, 0.001f, 0.001f);
                this.mStateChangedToEditParams = new StateChangedToEditParamsLow(0.5f, 0.5f, 0.2f, 0.45f, 0.001f, 0.001f, 0.001f);
                this.mStateChangedToNormalParams = new StateChangedToNormalParamsLow(0.5f, 0.5f, 0.2f, 0.45f, 0.001f, 0.001f, 0.001f);
                return;
            }
            this.mIconCollapseToNormalParams = new IconCollapseToNormalParamsHigh(0.5f, 0.3f, 0.2f, 0.5f, 0.2f, 0.5f, 0.001f, 0.001f, 0.001f);
            this.mIconExpandToEditParams = new IconExpandToEditParamsHigh(0.8f, 0.8f, 0.2f, 0.55f, 0.3f, 0.4f, 0.001f, 0.001f, 0.001f);
            this.mStateChangedToEditParams = new StateChangedToEditParamsHigh(0.5f, 0.8f, 0.25f, 0.5f, 0.001f, 0.001f, 0.001f);
            this.mStateChangedToNormalParams = new StateChangedToNormalParamsHigh(0.5f, 0.5f, 0.25f, 0.5f, 0.001f, 0.001f, 0.001f);
        }

        @Override // com.coui.appcompat.searchview.SearchBarParamProvider
        public IconCollapseToNormalParams getIconCollapseToNormalParams() {
            return this.mIconCollapseToNormalParams;
        }

        @Override // com.coui.appcompat.searchview.SearchBarParamProvider
        public IconExpandToEditParams getIconExpandToEditParams() {
            return this.mIconExpandToEditParams;
        }

        @Override // com.coui.appcompat.searchview.SearchBarParamProvider
        public StateChangedToEditParams getStateChangedToEditParams() {
            return this.mStateChangedToEditParams;
        }

        @Override // com.coui.appcompat.searchview.SearchBarParamProvider
        public StateChangedToNormalParams getStateChangedToNormalParams() {
            return this.mStateChangedToNormalParams;
        }
    }

    IconCollapseToNormalParams getIconCollapseToNormalParams();

    IconExpandToEditParams getIconExpandToEditParams();

    StateChangedToEditParams getStateChangedToEditParams();

    StateChangedToNormalParams getStateChangedToNormalParams();
}
