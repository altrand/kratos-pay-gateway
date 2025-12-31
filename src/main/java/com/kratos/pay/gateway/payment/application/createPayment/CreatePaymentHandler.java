package com.kratos.pay.gateway.payment.application.createPayment;

import com.kratos.pay.gateway.payment.domain.Payment;
import com.kratos.pay.gateway.payment.domain.enums.PaymentChannel;
import com.kratos.pay.gateway.payment.domain.repository.PaymentRepository;
import com.kratos.pay.gateway.payment.domain.vo.Money;
import com.kratos.pay.gateway.shared.http.GenericResponse;
import com.kratos.pay.gateway.shared.vo.Id;
import com.kratos.pay.gateway.shared.vo.PhoneNumber;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CreatePaymentHandler {
    private final PaymentRepository paymentRepository;

    public CreatePaymentHandler(
            PaymentRepository paymentRepository
    ) {
        this.paymentRepository = paymentRepository;
    }

    public CreatePaymentResponse handle(CreatePaymentCommand command) {
        var payment = Payment.Create(
                new Id(command.paymentId()),
                PaymentChannel.fromCode(command.paymentChannel()),
                new PhoneNumber(command.phoneNumber()),
                new Money(command.amount()));

        paymentRepository.add(payment);
        return new CreatePaymentResponse(payment.snapshot().id(), true);
    }
}
/*public class CreatePaymentHandler implements CommandHandler<CreatePaymentCommand, GenericResponse<CreatePaymentResponse>>{

    private static final Logger logger =
            LoggerFactory.getLogger(CreatePaymentHandler.class);

    private final PaymentRepository paymentRepository;

    public CreatePaymentHandler(
            PaymentRepository paymentRepository
    ) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    public GenericResponse<CreatePaymentResponse> handle(CreatePaymentCommand command)
            throws TransactionalException {

        var generic = new GenericResponse<CreatePaymentResponse>();
        var res = new CreatePaymentResponse();

        logger.info(
                "⏳ Début de la création d'un payment avec ID: {}",
                command.paymentId
        );

        var paymentOptional = paymentRepository.ofId(command.paymentId);

        if (paymentOptional.isEmpty()) {
            logger.warn(
                    "❌ École non trouvée pour l'ID: {}",
                    command.schoolId
            );
            throw new TransactionalException(
                    String.format(
                            SchoolMessage.NOT_FOUND_SCHOOL,
                            command.schoolId
                    )
            );
        }

        var schoolRoleWithName =
                schoolRoleRepository.ofSchoolIdAndName(command.schoolId, command.name);

        if (schoolRoleWithName.isPresent()) {
            logger.warn(
                    "⚠️ Le nom du rôle '{}' est déjà utilisé pour l'école {}",
                    command.name,
                    command.schoolId
            );
            res.status = false;
            res.message = String.format(
                    SchoolMessage.SCHOOL_ROLE_NAME_ALREADY_USED,
                    command.name
            );
            generic.response = res;
            return generic;
        }

        SchoolRole schoolRole;
        School school = schoolOptional.get();

        try {
            logger.info(
                    "✅ Création du rôle '{}' pour l'école {}",
                    command.name,
                    command.schoolId
            );

            schoolRole = school.createRole(
                    command.schoolRoleId,
                    command.name,
                    command.description,
                    RoleModuleList.fromArray(command.moduleIds)
            );

        } catch (EmptyRoleModuleListException | EmptySchoolRoleNameException e) {
            logger.error(
                    "❌ Erreur lors de la création du rôle: {}",
                    e.getMessage()
            );
            res.status = false;
            res.message = e.getMessage();
            generic.response = res;
            return generic;
        }

        *//*this.schoolRoleRepository.add(schoolRole);
        logger.info("📌 Rôle ajouté au repository");
*//*
        this.schoolRoleModuleRepository.addMany(schoolRole.roleModules());
        logger.info("📦 Modules du rôle enregistrés");

        res.status = true;
        res.message = SchoolMessage.SCHOOL_ROLE_CREATED;
        generic.response = res;

        logger.info(
                "✅ Création du rôle '{}' terminée avec succès pour l'école id={}",
                command.name,
                command.schoolId
        );

        return generic;
}*/
