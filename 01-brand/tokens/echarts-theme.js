/* =============================================================================
   SHAHIN DESIGN SYSTEM — ECharts theme generator (DEC-031)
   Charts are the ONE rendering dependency (Apache ECharts). These themes are
   generated FROM the design tokens (no hand-tuned chart colors). Registers
   "shahin-light" and "shahin-dark". Re-reads CSS vars so it stays in sync.

   Usage:
     <link rel="stylesheet" href="/tokens/index.css">
     <script src="https://cdn/echarts.min.js"></script>
     <script src="/tokens/echarts-theme.js"></script>
     // then: echarts.init(el, document.documentElement.dataset.theme==='dark'
     //                         ? 'shahin-dark' : 'shahin-light')
   ============================================================================= */
(function (global) {
  function readVars(themeAttr) {
    // Read tokens under a given [data-theme] by temporarily setting it on a probe.
    var probe = document.createElement('div');
    probe.setAttribute('data-theme', themeAttr);
    probe.style.cssText = 'position:absolute;visibility:hidden;pointer-events:none';
    document.body.appendChild(probe);
    var cs = getComputedStyle(probe);
    var v = function (n) { return cs.getPropertyValue(n).trim(); };
    var root = getComputedStyle(document.documentElement);
    var rv = function (n) { return root.getPropertyValue(n).trim(); };
    var theme = {
      // categorical series palette (DEC-015)
      color: [1,2,3,4,5,6,7,8].map(function (i) { return rv('--sh-dataviz-cat-' + i); }),
      backgroundColor: 'transparent',
      textStyle: {
        fontFamily: rv('--sh-font-en'),  // numerals locale-applied at format time (DEC-019)
        color: v('--sh-color-content-secondary')
      },
      title: { textStyle: { color: v('--sh-color-content-primary'),
        fontSize: parseInt(rv('--sh-text-heading-7')), fontWeight: rv('--sh-weight-medium') } },
      legend: { textStyle: { color: v('--sh-color-content-secondary') } },
      grid: { borderColor: v('--sh-chart-grid') },
      categoryAxis: axis(v), valueAxis: axis(v), timeAxis: axis(v), logAxis: axis(v),
      line: { lineStyle: { width: 2 }, symbolSize: 6, smooth: false },
      tooltip: {
        backgroundColor: v('--sh-color-surface-overlay'),
        borderColor: v('--sh-color-border-subtle'),
        textStyle: { color: v('--sh-color-content-primary') }
      },
      // sequential ramp for visualMap / heatmaps
      visualMap: { inRange: { color: [1,2,3,4,5,6,7,8,9,10].map(function (i) {
        return rv('--sh-dataviz-seq-' + i); }) } }
    };
    document.body.removeChild(probe);
    return theme;
  }
  function axis(v) {
    return {
      axisLine: { lineStyle: { color: v('--sh-chart-axis') } },
      axisTick: { lineStyle: { color: v('--sh-chart-axis') } },
      axisLabel: { color: v('--sh-chart-tick') },
      splitLine: { lineStyle: { color: v('--sh-chart-grid'), type: 'dashed' } }
    };
  }
  function register() {
    if (!global.echarts) { console.warn('[shahin] ECharts not loaded; theme not registered.'); return; }
    global.echarts.registerTheme('shahin-light', readVars('light'));
    global.echarts.registerTheme('shahin-dark',  readVars('dark'));
  }
  if (document.readyState !== 'loading') register();
  else document.addEventListener('DOMContentLoaded', register);
  global.shahinRegisterEChartsThemes = register; // re-call after token changes
})(typeof window !== 'undefined' ? window : this);
