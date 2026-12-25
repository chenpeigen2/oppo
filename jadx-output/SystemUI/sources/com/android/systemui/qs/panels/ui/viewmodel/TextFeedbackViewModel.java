package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.footer.domain.model.FooterTextButtonModel;
import com.android.systemui.qs.footer.ui.viewmodel.FooterTextButtonViewModel;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface TextFeedbackViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoFeedback implements TextFeedbackViewModel {
        public static final NoFeedback INSTANCE = new NoFeedback();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NoFeedback);
        }

        public final int hashCode() {
            return 2001002996;
        }

        public String toString() {
            return "NoFeedback";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LoadedTextFeedback implements TextFeedbackViewModel, FooterTextButtonViewModel {
        private final FooterTextButtonModel.FooterBasicButtonModel model;
        private final Function2 onClick;

        public LoadedTextFeedback(String str, Icon icon) {
            this(new FooterTextButtonModel.FooterBasicButtonModel(icon, str, false), (Function2) null);
        }

        public final FooterTextButtonModel.FooterBasicButtonModel component1() {
            return this.model;
        }

        public final Function2 component2() {
            return this.onClick;
        }

        public final LoadedTextFeedback copy(FooterTextButtonModel.FooterBasicButtonModel footerBasicButtonModel, Function2 function2) {
            return new LoadedTextFeedback(footerBasicButtonModel, function2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LoadedTextFeedback)) {
                return false;
            }
            LoadedTextFeedback loadedTextFeedback = (LoadedTextFeedback) obj;
            return Intrinsics.areEqual(this.model, loadedTextFeedback.model) && Intrinsics.areEqual(this.onClick, loadedTextFeedback.onClick);
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterTextButtonViewModel
        public Function2 getOnClick() {
            return this.onClick;
        }

        public final int hashCode() {
            int iHashCode = this.model.hashCode() * 31;
            Function2 function2 = this.onClick;
            return iHashCode + (function2 == null ? 0 : function2.hashCode());
        }

        public String toString() {
            return "LoadedTextFeedback(model=" + this.model + ", onClick=" + this.onClick + ")";
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterTextButtonViewModel
        public FooterTextButtonModel.FooterBasicButtonModel getModel() {
            return this.model;
        }

        public LoadedTextFeedback(FooterTextButtonModel.FooterBasicButtonModel footerBasicButtonModel, Function2 function2) {
            this.model = footerBasicButtonModel;
            this.onClick = function2;
        }
    }
}
