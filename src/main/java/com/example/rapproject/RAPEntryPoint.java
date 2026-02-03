package com.example.rapproject;

import org.eclipse.rap.rwt.application.AbstractEntryPoint;
import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Group;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.TabFolder;
import org.eclipse.swt.widgets.TabItem;
import org.eclipse.swt.widgets.Text;

import jakarta.annotation.PostConstruct;

public class RAPEntryPoint extends AbstractEntryPoint {

	private TabFolder myTabFolder;
	private TabItem myTabItem1;
	private TabItem myTabItem2;
	private TabItem myTabItem3;
	private TabItem myTabItem4;

	@PostConstruct
	public void createContents(Composite parent) {
		
		myTabFolder = new TabFolder(parent, SWT.NONE);
		myTabFolder.setBounds(5, 5, 684, 251);
		
		/* GENERAL SETTINGS */
		myTabItem1 = new TabItem(myTabFolder, SWT.NONE);
		myTabItem1.setText("General Settings");
		
		Composite generalSettingsComposite = new Composite(myTabFolder, SWT.NONE);
		generalSettingsComposite.setLayout(new GridLayout(2, true));
		
		Label clockSelectionLabel = new Label(generalSettingsComposite, SWT.NONE);
		clockSelectionLabel.setText("Clock Selection");
		clockSelectionLabel.setToolTipText("GTM CMU_CLK to be selected. Any of the clock that is enabled in the GTM_GENERIC can be selected.");
		
		Combo clockSelection = new Combo(generalSettingsComposite, SWT.NONE);
		clockSelection.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		clockSelection.setItems(new String[] {"CMU_CLOCK0", "CMU_CLOCK1", "CMU_CLOCK2", "CMU_CLOCK3", "CMU_CLOCK4", "CMU_CLOCK5", "CMU_CLOCK6", "CMU_CLOCK7"});
		clockSelection.select(0);
		clockSelection.setToolTipText("");
		
		Label clockSourceFLabel = new Label(generalSettingsComposite, SWT.NONE);
		clockSourceFLabel.setText("Clock source frequency [MHz]");
		clockSourceFLabel.setToolTipText("Defines the Clock source frequency.");
		
		Text clockSourceF = new Text(generalSettingsComposite, SWT.READ_ONLY);
		clockSourceF.setText("100");
		clockSourceF.setToolTipText("");
		clockSourceF.setEnabled(false);
		
		Label maxInputFLabel = new Label(generalSettingsComposite, SWT.NONE);
		maxInputFLabel.setText("Maximum Input Frequency [MHz]");
		maxInputFLabel.setToolTipText("This value indicates the maximum input signal frequency that can be captured and calculated.");
		
		Text maxInputF = new Text(generalSettingsComposite, SWT.READ_ONLY);
		maxInputF.setText("50.0");
		maxInputF.setEnabled(false);
		
		Label timerResLabel = new Label(generalSettingsComposite, SWT.NONE);
		timerResLabel.setText("Timer Resolution [nsec] / Timer Period [msec]");
		timerResLabel.setToolTipText("Timer resolution indicates the single time unit / one counter timing value.\r\nTimer period indicates the overflow time of the timer.\r\nBoth these values are used to calculate period and duty cycle of the input signal.");
			
		Text timerRes = new Text(generalSettingsComposite, SWT.READ_ONLY);
		timerRes.setText("None");
		timerRes.setEnabled(false);
		
		Label edgeSelectionLabel = new Label(generalSettingsComposite, SWT.NONE);
		edgeSelectionLabel.setText("Capture Trigger");
		edgeSelectionLabel.setToolTipText("Select for which edges the capturing has to be done.\r\n");
			
		Combo edgeSelection = new Combo(generalSettingsComposite, SWT.NONE);
		edgeSelection.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		edgeSelection.setItems(new String[] {"Rising Edge", "Falling Edge", "Both Edge"});
		edgeSelection.select(2);
		edgeSelection.setToolTipText("Rising Edge : Trigger will be made only for Rising Edges.\r\nFalling Edge : Trigger will be made only for Falling Edges.\r\nBoth Edge	: Trigger will be made for both Rising and Falling Edges.\r\nPWM : Trigger will be made for PWM input.");
		
		Label initCheckLabel = new Label(generalSettingsComposite, SWT.NONE);
		initCheckLabel.setText("Start Counter after Initialization");
		initCheckLabel.setToolTipText("Start capture timer immediately after initialization. If this is not enabled, a separate API is provided to start the timer when needed.\r\n\rEnable for:\r\nPWM and Duty Cycle Calculation\r\nIndipendent Evenets\r\nNon-Critical Timing\r\nContinuos Capture\r\n\rDisable for:\r\nPre-Synchronization\r\nWindowing\r\nTime Critical\r\nLatency Management\r\nResource Preparation");
		
		Button initCheck = new Button(generalSettingsComposite, SWT.CHECK);
		initCheck.setSelection(true);
		
		myTabItem1.setControl(generalSettingsComposite);
		
		
		/* ADVANCED SETTINGS */
		myTabItem2 = new TabItem(myTabFolder, SWT.NONE);
		myTabItem2.setText("Advanced Settings");
		
		Group filterSettingsGroup = new Group(myTabFolder, SWT.NONE);
		filterSettingsGroup.setText("Filter Settings");
		
		filterSettingsGroup.setLayout(new GridLayout(2, true));
		filterSettingsGroup.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		
		Label risingEdgeMLabel = new Label(filterSettingsGroup, SWT.NONE);
		risingEdgeMLabel.setText("Rising Edge Mode");
		risingEdgeMLabel.setToolTipText("Select the mode for the rising edge filter or None:");
		
		Combo risingEdgeM = new Combo(filterSettingsGroup, SWT.NONE);
		risingEdgeM.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		risingEdgeM.setItems(new String[] {"Immediate Edge Propagation", "Individual De-glitch Time Mode (up/down counter)", "Individual De-glitch Time Mode (hold counter)", "None"});
		risingEdgeM.select(3);
		
		Label risingEdgeFTLabel = new Label(filterSettingsGroup, SWT.NONE);
		risingEdgeFTLabel.setText("Rising Edge Filter Time (s)");
		risingEdgeFTLabel.setToolTipText("Setting the filter time for the rising edge.");
		risingEdgeFTLabel.setEnabled(false);
		
		Text risingEdgeFT = new Text(filterSettingsGroup, SWT.READ_ONLY);
		risingEdgeFT.setText("0.0");
		risingEdgeFT.setEnabled(false);
		
		Label fallingEdgeMLabel = new Label(filterSettingsGroup, SWT.NONE);
		fallingEdgeMLabel.setText("Falling Edge Mode");
		fallingEdgeMLabel.setToolTipText("Select the mode for the falling edge filter or None:");
		
		Combo fallingEdgeM = new Combo(filterSettingsGroup, SWT.NONE);
		fallingEdgeM.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		fallingEdgeM.setItems(new String[] {"Immediate Edge Propagation", "Individual De-glitch Time Mode (up/down counter)", "Individual De-glitch Time Mode (hold counter)", "None"});
		fallingEdgeM.select(3);
		
		Label fallingEdgeFTLabel = new Label(filterSettingsGroup, SWT.NONE);
		fallingEdgeFTLabel.setText("Falling Edge Filter Time (s)");
		fallingEdgeFTLabel.setToolTipText("Setting the filter time for the falling edge.");
		fallingEdgeFTLabel.setEnabled(false);
		
		Text fallingEdgeFT = new Text(filterSettingsGroup, SWT.READ_ONLY);
		fallingEdgeFT.setText("0.0");
		fallingEdgeFT.setEnabled(false);
		
		Label filterClockLabel = new Label(filterSettingsGroup, SWT.NONE);
		filterClockLabel.setText("Filter Clock");
		filterClockLabel.setToolTipText("Select the filter clock.");
		
		Combo filterClock = new Combo(filterSettingsGroup, SWT.NONE);
		filterClock.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		filterClock.setItems(new String[] {"CMU_CLOCK0", "CMU_CLOCK1", "CMU_CLOCK6", "CMU_CLOCK7"});
		filterClock.select(0);
		
		Label maxFilterTLabel = new Label(filterSettingsGroup, SWT.NONE);
		maxFilterTLabel.setText("Max Filter Time (s)");
		maxFilterTLabel.setToolTipText("The max for the Filter Timer in Seconds.");
		
		Text maxFilterT = new Text(filterSettingsGroup, SWT.READ_ONLY);
		maxFilterT.setText("None");
		maxFilterT.setEnabled(false);
		
		myTabItem2.setControl(filterSettingsGroup);
		
		/* PIN SETTINGS */
		myTabItem3 = new TabItem(myTabFolder, SWT.NONE);
		myTabItem3.setText("Pin Settings");
		
		Composite pinSettingsComposite = new Composite(myTabFolder, SWT.NONE);
		pinSettingsComposite.setLayout(new GridLayout(2, true));
		
		Label autoConnectLabel = new Label(pinSettingsComposite, SWT.NONE);
		autoConnectLabel.setText("Input Auto-Connect");
		autoConnectLabel.setToolTipText("Enabled: GPIO pin allocation and connection are done automatically by the APP.\r\nDisabled: The user to make the connection manually.");
		
		Button autoConnectCheck = new Button(pinSettingsComposite, SWT.CHECK);
		autoConnectCheck.setSelection(true);
		
		Label inputModeLabel = new Label(pinSettingsComposite, SWT.NONE);
		inputModeLabel.setText("Mode");
		inputModeLabel.setToolTipText("Select Pull up/Pull down device connection.");
		
		Combo inputMode = new Combo(pinSettingsComposite, SWT.NONE);
		inputMode.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		inputMode.setItems(new String[] {"Tristate", "Pull Up", "Pull Down"});
		inputMode.select(2);
		
		Label inputLevelLabel = new Label(pinSettingsComposite, SWT.NONE);
		inputLevelLabel.setText("VIH/VIL Levels");
		inputLevelLabel.setToolTipText("Select desired input VIH and VIL levels. Actual VIH/VIL can be referred in data-sheet.");
		
		Combo inputLevel = new Combo(pinSettingsComposite, SWT.NONE);
		inputLevel.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		inputLevel.setItems(new String[] {"Automotive", "TTL (5V)", "TTL (3.3V)"});
		inputLevel.select(0);
		
		myTabItem3.setControl(pinSettingsComposite);
		
		/* EVENT SETTINGS */
		myTabItem4 = new TabItem(myTabFolder, SWT.NONE);
		myTabItem4.setText("Event Settings");
		
		Composite eventSettingsComposite = new Composite(myTabFolder, SWT.NONE);
		eventSettingsComposite.setLayout(new GridLayout(2, true));
		
		Label captureEventLabel = new Label(eventSettingsComposite, SWT.NONE);
		captureEventLabel.setText("Capture Event");
		captureEventLabel.setToolTipText("With the events on capture operation (counter capture / counter overflow), select whichaction needs to be performed.");
		
		Combo captureEvent = new Combo(eventSettingsComposite, SWT.NONE);
		captureEvent.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		captureEvent.setItems(new String[] {"Input Characteristics Analysis", "User Defined Handler"});
		captureEvent.setToolTipText("Input Characteristics Analysis:\r\nPWM's Period and Dutycycle values can be calculated. User can call related APIs to know the values. In this mode, ISR will be prepared by this APP internally. The CPU core to handle the ISR can be selected by changing connection to CPU_CORE. \r\n\rUser Defined Handler:\r\nISR can be implmented by user. In this mode, the events used can be enabled individually. The enabled events are available to the user's own ISR by connecting respective signal port to INTERRUPT_CONFIG.");
		captureEvent.select(0);
		
		Label counterCaptureLabel = new Label(eventSettingsComposite, SWT.NONE);
		counterCaptureLabel.setText("Counter Capture");
		counterCaptureLabel.setToolTipText("If checked, an event will happen when counter is captured.\r\nIn Input Characteristics Analysis mode, it is always checked.\r\nIn User Defined Handler mode, related signal port will appear on the APP box.");
		
		Button counterCaptureCheck = new Button(eventSettingsComposite, SWT.CHECK);
		counterCaptureCheck.setSelection(true);
		counterCaptureCheck.setEnabled(false);
		counterCaptureCheck.setBounds(0, 0, 18, 18);
		
		Label counterOverflowLabel = new Label(eventSettingsComposite, SWT.NONE);
		counterOverflowLabel.setText("Counter Overflow");
		counterOverflowLabel.setToolTipText("If checked, an event will happen when counter is overflowed.\r\nIn Input Characteristics Analysis mode, it is always checked.\r\nIn User Defined Handler mode, related signal port will appear on the APP box.");
		
		Button counterOverflowCheck = new Button(eventSettingsComposite, SWT.CHECK);
		counterOverflowCheck.setSelection(true);
		counterOverflowCheck.setEnabled(false);
		counterOverflowCheck.setBounds(0, 0, 18, 18);
		
		myTabItem4.setControl(eventSettingsComposite);
	}
	
}
