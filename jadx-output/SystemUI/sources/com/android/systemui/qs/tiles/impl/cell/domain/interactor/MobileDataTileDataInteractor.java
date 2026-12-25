package com.android.systemui.qs.tiles.impl.cell.domain.interactor;

import android.content.Context;
import android.os.UserHandle;
import android.text.Html;
import com.android.systemui.R;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import com.android.systemui.user.data.repository.UserRepository;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MobileDataTileDataInteractor implements QSTileDataInteractor {
    private final ConnectivityConstants connectivityConstants;
    private final Context context;
    private final MobileContextProvider mobileContextProvider;
    private final Flow mobileDataContentName;
    private final Flow mobileDescriptionFlow;
    private final MobileIconsInteractor mobileIconsInteractor;
    private final UserRepository userRepository;

    public MobileDataTileDataInteractor(Context context, UserRepository userRepository, MobileIconsInteractor mobileIconsInteractor, MobileContextProvider mobileContextProvider, ConnectivityConstants connectivityConstants) {
        this.context = context;
        this.userRepository = userRepository;
        this.mobileIconsInteractor = mobileIconsInteractor;
        this.mobileContextProvider = mobileContextProvider;
        this.connectivityConstants = connectivityConstants;
        this.mobileDataContentName = FlowKt.transformLatest(mobileIconsInteractor.getActiveDataIconInteractor(), new MobileDataTileDataInteractor$special$$inlined$flatMapLatest$1(this, null));
        this.mobileDescriptionFlow = FlowKt.transformLatest(mobileIconsInteractor.getActiveDataIconInteractor(), new MobileDataTileDataInteractor$special$$inlined$flatMapLatest$2(this, null));
    }

    public static final CharSequence access$mobileDataContentConcat(MobileDataTileDataInteractor mobileDataTileDataInteractor, String str, CharSequence charSequence) {
        mobileDataTileDataInteractor.getClass();
        return charSequence == null ? str != null ? str : "" : str == null ? Html.fromHtml(charSequence.toString(), 0) : Html.fromHtml(mobileDataTileDataInteractor.context.getString(R.string.mobile_carrier_text_format, str, charSequence), 0);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.valueOf(this.connectivityConstants.getHasDataCapabilities() && userHandle.getIdentifier() == this.userRepository.getMainUserId()));
    }

    public final boolean isTileSupported() {
        return this.connectivityConstants.getHasDataCapabilities();
    }

    public final Flow tileData() {
        return FlowKt.transformLatest(this.mobileIconsInteractor.getDefaultDataIconInteractor(), new MobileDataTileDataInteractor$tileData$$inlined$flatMapLatest$1(this, null));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        return tileData();
    }
}
