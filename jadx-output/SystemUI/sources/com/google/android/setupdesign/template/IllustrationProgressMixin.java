package com.google.android.setupdesign.template;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewStub;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.partnerconfig.ResourceEntry;
import com.google.android.setupcompat.template.Mixin;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.GlifLayout;
import com.google.android.setupdesign.view.IllustrationVideoView;
import java.io.IOException;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class IllustrationProgressMixin implements Mixin {
    public static final Logger LOG = new Logger("IllustrationProgressMixin");
    public Context context;
    public GlifLayout glifLayout;
    public ProgressConfig progressConfig;
    public String progressDescription;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum ProgressConfig {
        CONFIG_DEFAULT(PartnerConfig.CONFIG_PROGRESS_ILLUSTRATION_DEFAULT),
        /* JADX INFO: Fake field, exist only in values array */
        CONFIG_ACCOUNT(PartnerConfig.CONFIG_PROGRESS_ILLUSTRATION_ACCOUNT),
        /* JADX INFO: Fake field, exist only in values array */
        CONFIG_CONNECTION(PartnerConfig.CONFIG_PROGRESS_ILLUSTRATION_CONNECTION),
        /* JADX INFO: Fake field, exist only in values array */
        CONFIG_UPDATE(PartnerConfig.CONFIG_PROGRESS_ILLUSTRATION_UPDATE);

        private final PartnerConfig config;

        ProgressConfig(PartnerConfig partnerConfig) {
            if (partnerConfig.getResourceType() == PartnerConfig.ResourceType.ILLUSTRATION) {
                this.config = partnerConfig;
            } else {
                Path$$ExternalSyntheticBUOutline0.m("Illustration progress only allow illustration resource");
                throw null;
            }
        }

        public PartnerConfig getPartnerConfig() {
            return this.config;
        }
    }

    private View getProgressIllustrationLayout() throws IllegalStateException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException, SecurityException, IllegalArgumentException {
        ViewStub viewStub;
        GlifLayout glifLayout = this.glifLayout;
        if (glifLayout.findViewById(R.id.sud_layout_progress_illustration) == null && (viewStub = (ViewStub) glifLayout.findManagedViewById(R.id.sud_layout_illustration_progress_stub)) != null) {
            viewStub.inflate();
            setIllustrationResource();
        }
        return glifLayout.findViewById(R.id.sud_layout_progress_illustration);
    }

    public final void setIllustrationResource() throws IllegalStateException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException, SecurityException, IllegalArgumentException {
        GlifLayout glifLayout = this.glifLayout;
        IllustrationVideoView illustrationVideoView = (IllustrationVideoView) glifLayout.findManagedViewById(R.id.sud_progress_illustration);
        ProgressBar progressBar = (ProgressBar) glifLayout.findManagedViewById(R.id.sud_progress_bar);
        ResourceEntry illustrationResourceEntry = PartnerConfigHelper.get(this.context).getIllustrationResourceEntry(this.context, this.progressConfig.getPartnerConfig());
        if (illustrationResourceEntry == null) {
            progressBar.setVisibility(0);
            illustrationVideoView.setVisibility(8);
        } else {
            progressBar.setVisibility(8);
            illustrationVideoView.setVisibility(0);
            illustrationVideoView.setVideoResourceEntry(illustrationResourceEntry);
        }
    }

    public void setProgressConfig(ProgressConfig progressConfig) throws IllegalStateException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException, SecurityException, IllegalArgumentException {
        this.progressConfig = progressConfig;
        if (this.glifLayout.findViewById(R.id.sud_layout_progress_illustration) != null) {
            setIllustrationResource();
        }
    }

    public void setProgressIllustrationDescription(String str) {
        View progressIllustrationLayout;
        this.progressDescription = str;
        View viewFindViewById = this.glifLayout.findViewById(R.id.sud_layout_progress_illustration);
        if (viewFindViewById == null || viewFindViewById.getVisibility() != 0 || (progressIllustrationLayout = getProgressIllustrationLayout()) == null) {
            return;
        }
        TextView textView = (TextView) progressIllustrationLayout.findViewById(R.id.sud_layout_description);
        if (str != null) {
            textView.setVisibility(0);
            textView.setText(str);
        } else {
            textView.setVisibility(4);
            textView.setText(str);
        }
    }

    public void setShown(boolean z) throws IllegalStateException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException, SecurityException, IllegalArgumentException {
        TextView textView;
        LOG.atInfo("setShown(" + z + ")");
        if (!z) {
            View viewFindViewById = this.glifLayout.findViewById(R.id.sud_layout_progress_illustration);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
                return;
            }
            return;
        }
        View progressIllustrationLayout = getProgressIllustrationLayout();
        if (progressIllustrationLayout != null) {
            progressIllustrationLayout.setVisibility(0);
            if (this.progressDescription == null || (textView = (TextView) progressIllustrationLayout.findViewById(R.id.sud_layout_description)) == null) {
                return;
            }
            textView.setVisibility(0);
            textView.setText(this.progressDescription);
        }
    }
}
