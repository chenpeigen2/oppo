package com.android.systemui.qs.tiles.impl.irecording.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.irecording.data.model.IssueRecordingModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IssueRecordingMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    /* renamed from: $r8$lambda$JJecGEL3lj1F_v0nv1e-DOszXKs, reason: not valid java name */
    public static Unit m6536$r8$lambda$JJecGEL3lj1F_v0nv1eDOszXKs(boolean z, IssueRecordingMapper issueRecordingMapper, QSTileState.Builder builder) {
        Icon.Loaded loaded;
        if (z) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
            builder.setSecondaryLabel(issueRecordingMapper.resources.getString(R.string.qs_record_issue_stop));
            loaded = new Icon.Loaded(issueRecordingMapper.resources.getDrawable(R.drawable.qs_record_issue_icon_on, issueRecordingMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.qs_record_issue_icon_on), 8);
        } else {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
            builder.setSecondaryLabel(issueRecordingMapper.resources.getString(R.string.qs_record_issue_start));
            loaded = new Icon.Loaded(issueRecordingMapper.resources.getDrawable(R.drawable.qs_record_issue_icon_off, issueRecordingMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.qs_record_issue_icon_off), 8);
        }
        builder.setIcon(loaded);
        builder.setSupportedActions(SetsKt__SetsJVMKt.setOf(QSTileState.UserAction.CLICK));
        builder.setContentDescription(((Object) builder.getLabel()) + ", " + ((Object) builder.getSecondaryLabel()));
        return Unit.INSTANCE;
    }

    public IssueRecordingMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final /* synthetic */ QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        return m6537mapKVWVG2k(qSTileConfig, ((IssueRecordingModel) obj).isRecording);
    }

    /* renamed from: map-KVWVG2k, reason: not valid java name */
    public QSTileState m6537mapKVWVG2k(QSTileConfig qSTileConfig, boolean z) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        IssueRecordingMapper$$ExternalSyntheticLambda0 issueRecordingMapper$$ExternalSyntheticLambda0 = new IssueRecordingMapper$$ExternalSyntheticLambda0();
        issueRecordingMapper$$ExternalSyntheticLambda0.f$0 = z;
        issueRecordingMapper$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, issueRecordingMapper$$ExternalSyntheticLambda0);
    }
}
