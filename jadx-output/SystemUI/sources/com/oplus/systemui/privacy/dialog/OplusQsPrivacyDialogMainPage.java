package com.oplus.systemui.privacy.dialog;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.systemui.R;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsPrivacyDialogMainPage extends OplusQSPrivacyDialogPage {
    public static final Companion Companion = new Companion();
    private static final String TAG = "QsPrivacyDialogMainPage";
    private final OplusQsPrivacyDialogMainPageAdapter appListAdapter;
    private List<QSPrivacyDialogElement> privacyElementList;
    private View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQsPrivacyDialogMainPage(Context context, OplusQSPrivacyDialogController oplusQSPrivacyDialogController, List<QSPrivacyDialogElement> list) {
        super(context, oplusQSPrivacyDialogController);
        this.privacyElementList = list;
        this.appListAdapter = new OplusQsPrivacyDialogMainPageAdapter(oplusQSPrivacyDialogController.getCallBack());
    }

    public final List<QSPrivacyDialogElement> getPrivacyElementList() {
        return this.privacyElementList;
    }

    @Override // com.oplus.systemui.privacy.dialog.OplusQSPrivacyDialogPage, com.oplus.systemui.media.output.page.IOplusPage
    public View getView() {
        View viewInflate = this.view;
        if (viewInflate == null) {
            viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.oplus_qs_privacy_dialog, (ViewGroup) null);
            COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) viewInflate.requireViewById(R.id.text);
            cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            this.appListAdapter.setData(this.privacyElementList);
            cOUIRecyclerView.setAdapter(this.appListAdapter);
            if (this.appListAdapter.getItemCount() == 0) {
                cOUIRecyclerView.setVisibility(8);
            } else {
                cOUIRecyclerView.setVisibility(0);
            }
            if (OplusQSPrivacyData.isPrivacyIconNeedUseNightColor(getContext())) {
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.header_icon);
                if (imageView != null) {
                    imageView.setImageTintList(ColorStateList.valueOf(imageView.getContext().getColor(R.color.oplus_qs_privacy_icon_color_light)));
                }
                View viewFindViewById = viewInflate.findViewById(R.id.header_divider);
                if (viewFindViewById != null) {
                    viewFindViewById.setBackgroundColor(viewFindViewById.getContext().getColor(R.color.coui_color_divider_light));
                }
            }
            this.view = viewInflate;
        }
        return viewInflate;
    }

    public final void setPrivacyElementList(List<QSPrivacyDialogElement> list) {
        this.privacyElementList = list;
    }

    public final void updateData(List<QSPrivacyDialogElement> list) {
        this.privacyElementList = list;
    }
}
