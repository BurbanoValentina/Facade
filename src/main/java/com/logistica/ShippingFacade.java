package com.logistica;

public class ShippingFacade {

    private CustomerValidator customerValidator;
    private TarifasService tarifasService;
    private ReglasAduanaService aduanaService;
    private InventarioBodegasService bodegasService;
    private TrackingService trackingService;
    private EmailNotifier emailNotifier;
    private LabelPrinter labelPrinter;

    public ShippingFacade() {
        this.customerValidator = new CustomerValidator();
        this.tarifasService = new TarifasService();
        this.aduanaService = new ReglasAduanaService();
        this.bodegasService = new InventarioBodegasService();
        this.trackingService = new TrackingService();
        this.emailNotifier = new EmailNotifier();
        this.labelPrinter = new LabelPrinter();
    }

    public ShippingResult procesarEnvio(Cliente cliente, Paquete paquete) throws BusinessException {

        // 1. Validate customer
        customerValidator.validar(cliente);

        // 2. Calculate cost
        double costo = tarifasService.calcularCosto(paquete);

        // 3. Customs rules
        aduanaService.validar(paquete);

        // 4. Assign warehouse/route
        String bodegaAsignada = bodegasService.asignarRuta(paquete);

        // 5. Generate tracking code
        String tracking = trackingService.generarTracking();

        // 6. Send confirmation email (simulated)
        String emailMsg = emailNotifier.enviarConfirmacion(cliente, tracking, costo);

        // 7. Print label (simulated)
        String etiqueta = labelPrinter.imprimirEtiqueta(paquete, tracking, costo, bodegaAsignada);

        String detalle = emailMsg + "\n\n" + etiqueta;

        return new ShippingResult(tracking, costo, bodegaAsignada, detalle);
    }
}